import { CommonModule } from '@angular/common';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

type Section = 'clients' | 'equipment';
interface ClientRecord {
  idClient?: number;
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
  numPermis: string;
  dateInscription: string;
}
interface EquipmentRecord { idEquipement?: number; libelle: string; }

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="shell">
      <aside class="sidebar">
        <a class="brand" href="#" aria-label="AutoLoc home"><span class="brand-mark">A</span><span>autoloc<span class="brand-dot">.</span><small>FLEET MANAGEMENT</small></span></a>
        <div class="nav-caption">WORKSPACE</div>
        <button class="nav-item" [class.active]="section === 'clients'" (click)="select('clients')"><span class="nav-icon">♙</span> Clients <span class="nav-count">{{ clients.length }}</span></button>
        <button class="nav-item" [class.active]="section === 'equipment'" (click)="select('equipment')"><span class="nav-icon">▦</span> Equipment <span class="nav-count">{{ equipment.length }}</span></button>
        <div class="sidebar-bottom"><span class="online-dot"></span> API connection <small>localhost:8083</small></div>
      </aside>

      <main class="main-content">
        <header class="topbar"><div class="breadcrumb">Workspace <span>/</span> {{ section === 'clients' ? 'Clients' : 'Equipment' }}</div><div class="top-user"><span class="avatar">A</span><span>Administrator<small>AutoLoc manager</small></span></div></header>
        <section class="page">
          <div class="page-heading"><div><div class="eyebrow">MANAGEMENT</div><h1>{{ section === 'clients' ? 'Clients' : 'Equipment' }}</h1><p>{{ section === 'clients' ? 'Manage your customer records and driving licence details.' : 'Keep track of the equipment available for your fleet.' }}</p></div><button class="primary-button" (click)="openCreate()"><span>＋</span> {{ section === 'clients' ? 'Add client' : 'Add equipment' }}</button></div>
          <div class="stats-row"><div class="stat-card"><div class="stat-label">TOTAL {{ section === 'clients' ? 'CLIENTS' : 'EQUIPMENT' }}</div><div class="stat-value">{{ section === 'clients' ? clients.length : equipment.length }}<span class="stat-symbol">↗</span></div><div class="stat-note">Records in your workspace</div></div><div class="stat-card"><div class="stat-label">SERVICE STATUS</div><div class="status-line"><span class="online-dot"></span> Connected</div><div class="stat-note">Spring Boot API · Port 8086</div></div><div class="stat-card welcome-card"><div class="welcome-icon">✦</div><div><div class="stat-label">AUTOLoc OVERVIEW</div><div class="welcome-title">Your fleet, in focus.</div><div class="stat-note">Simple tools for smoother operations.</div></div></div></div>
          <div class="table-card">
            <div class="table-toolbar"><div><h2>{{ section === 'clients' ? 'All clients' : 'All equipment' }}</h2><span class="table-subtitle">{{ section === 'clients' ? 'A directory of registered customers' : 'Equipment available to assign to vehicles' }}</span></div><label class="search-box"><span>⌕</span><input [(ngModel)]="search" [placeholder]="section === 'clients' ? 'Search clients...' : 'Search equipment...'" aria-label="Search records"></label></div>
            <div *ngIf="error" class="alert">{{ error }}</div>
            <div *ngIf="loading" class="loading">Loading records…</div>
            <div class="table-wrap" *ngIf="!loading">
              <table *ngIf="section === 'clients'; else equipmentTable">
                <thead><tr><th>CLIENT</th><th>EMAIL ADDRESS</th><th>PHONE</th><th>DRIVER LICENCE</th><th>REGISTERED</th><th></th></tr></thead>
                <tbody><tr *ngFor="let client of filteredClients"><td><div class="person-cell"><span class="person-avatar">{{ initials(client) }}</span><span class="person-name">{{ client.prenom }} {{ client.nom }}<small>#CL-{{ client.idClient }}</small></span></div></td><td>{{ client.email }}</td><td>{{ client.telephone }}</td><td><span class="licence-tag">{{ client.numPermis }}</span></td><td>{{ client.dateInscription | date:'MMM d, y' }}</td><td class="actions"><button class="icon-button" title="Edit client" (click)="editClient(client)">✎</button><button class="icon-button danger" title="Delete client" (click)="removeClient(client)">⌫</button></td></tr>
                  <tr *ngIf="filteredClients.length === 0"><td colspan="6" class="empty">{{ search ? 'No clients match your search.' : 'No clients yet. Add your first client to get started.' }}</td></tr>
                </tbody>
              </table>
              <ng-template #equipmentTable><table><thead><tr><th>EQUIPMENT</th><th>REFERENCE</th><th>STATUS</th><th></th></tr></thead><tbody><tr *ngFor="let item of filteredEquipment"><td><div class="person-cell"><span class="equipment-icon">▦</span><span class="person-name">{{ item.libelle }}<small>Fleet equipment</small></span></div></td><td><span class="licence-tag">EQ-{{ item.idEquipement }}</span></td><td><span class="availability"><span class="online-dot"></span> Available</span></td><td class="actions"><button class="icon-button" title="Edit equipment" (click)="editEquipment(item)">✎</button><button class="icon-button danger" title="Delete equipment" (click)="removeEquipment(item)">⌫</button></td></tr><tr *ngIf="filteredEquipment.length === 0"><td colspan="4" class="empty">{{ search ? 'No equipment matches your search.' : 'No equipment yet. Add your first item to get started.' }}</td></tr></tbody></table></ng-template>
            </div>
            <div class="table-footer">Showing <strong>{{ section === 'clients' ? filteredClients.length : filteredEquipment.length }}</strong> of {{ section === 'clients' ? clients.length : equipment.length }} records <button class="refresh-button" (click)="load()">↻ Refresh</button></div>
          </div>
          <footer>AutoLoc <span>·</span> Fleet management made simple <span class="footer-right">Spring Boot API</span></footer>
        </section>
      </main>
    </div>

    <div class="modal-backdrop" *ngIf="modalOpen" (click)="closeModal()">
      <section class="modal" role="dialog" aria-modal="true" (click)="$event.stopPropagation()">
        <button class="modal-close" (click)="closeModal()" aria-label="Close">×</button>
        <div class="eyebrow">{{ editingId ? 'UPDATE RECORD' : 'NEW RECORD' }}</div>
        <h2>{{ section === 'clients' ? (editingId ? 'Edit client' : 'Add a client') : (editingId ? 'Edit equipment' : 'Add equipment') }}</h2>
        <form *ngIf="section === 'clients'; else equipmentFormTemplate" (ngSubmit)="saveClient()">
          <div class="form-grid"><label>First name<input name="prenom" [(ngModel)]="clientForm.prenom" required maxlength="100"></label><label>Last name<input name="nom" [(ngModel)]="clientForm.nom" required maxlength="100"></label><label class="wide">Email address<input type="email" name="email" [(ngModel)]="clientForm.email" required maxlength="150"></label><label>Phone number<input name="telephone" [(ngModel)]="clientForm.telephone" required maxlength="20"></label><label>Driving licence<input name="numPermis" [(ngModel)]="clientForm.numPermis" required maxlength="50"></label><label class="wide">Registration date<input type="date" name="dateInscription" [(ngModel)]="clientForm.dateInscription" required></label></div>
          <div class="form-error" *ngIf="error">{{ error }}</div><div class="modal-actions"><button type="button" class="secondary-button" (click)="closeModal()">Cancel</button><button class="primary-button" [disabled]="saving">{{ saving ? 'Saving…' : (editingId ? 'Save changes' : 'Create client') }}</button></div>
        </form>
              <ng-template #equipmentFormTemplate><form (ngSubmit)="saveEquipment()"><label class="equipment-label">Equipment name<input name="libelle" [(ngModel)]="equipmentForm.libelle" required maxlength="100" placeholder="e.g. GPS navigation"></label><div class="form-error" *ngIf="error">{{ error }}</div><div class="modal-actions"><button type="button" class="secondary-button" (click)="closeModal()">Cancel</button><button class="primary-button" [disabled]="saving">{{ saving ? 'Saving…' : (editingId ? 'Save changes' : 'Create equipment') }}</button></div></form></ng-template>
      </section>
    </div>
  `
})
export class AppComponent implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8083/api/api';
  section: Section = 'clients';
  clients: ClientRecord[] = [];
  equipment: EquipmentRecord[] = [];
  search = '';
  loading = false;
  saving = false;
  error = '';
  modalOpen = false;
  editingId?: number;
  clientForm = this.emptyClient();
  equipmentForm: EquipmentRecord = { libelle: '' };

  ngOnInit(): void { this.load(); }
  get filteredClients(): ClientRecord[] {
    const term = this.search.toLowerCase().trim();
    return this.clients.filter(item => `${item.nom} ${item.prenom} ${item.email} ${item.telephone} ${item.numPermis}`.toLowerCase().includes(term));
  }
  get filteredEquipment(): EquipmentRecord[] {
    const term = this.search.toLowerCase().trim();
    return this.equipment.filter(item => item.libelle.toLowerCase().includes(term));
  }
  select(section: Section): void { this.section = section; this.search = ''; this.error = ''; this.load(); }
  load(): void {
    this.loading = true; this.error = '';
    const requestedSection = this.section;
    if (requestedSection === 'clients') {
      this.http.get<ClientRecord[]>(`${this.baseUrl}/clients`).subscribe({
        next: rows => { this.clients = rows; this.loading = false; },
        error: (err: unknown) => { this.loading = false; this.error = this.apiError(err); }
      });
    } else {
      this.http.get<EquipmentRecord[]>(`${this.baseUrl}/equipements`).subscribe({
        next: rows => { this.equipment = rows; this.loading = false; },
        error: (err: unknown) => { this.loading = false; this.error = this.apiError(err); }
      });
    }
  }
  openCreate(): void { this.editingId = undefined; this.error = ''; this.clientForm = this.emptyClient(); this.equipmentForm = { libelle: '' }; this.modalOpen = true; }
  editClient(client: ClientRecord): void { this.editingId = client.idClient; this.clientForm = { ...client }; this.error = ''; this.modalOpen = true; }
  editEquipment(item: EquipmentRecord): void { this.editingId = item.idEquipement; this.equipmentForm = { ...item }; this.error = ''; this.modalOpen = true; }
  saveClient(): void {
    this.saving = true; this.error = '';
    const url = this.editingId ? `${this.baseUrl}/clients/${this.editingId}` : `${this.baseUrl}/clients/add`;
    const request = this.editingId ? this.http.put<ClientRecord>(url, this.clientForm) : this.http.post<ClientRecord>(url, this.clientForm);
    request.subscribe({ next: () => { this.saving = false; this.closeModal(); this.load(); }, error: err => { this.saving = false; this.error = this.apiError(err); } });
  }
  saveEquipment(): void {
    this.saving = true; this.error = '';
    const url = this.editingId ? `${this.baseUrl}/equipements/${this.editingId}` : `${this.baseUrl}/equipements/add`;
    const request = this.editingId ? this.http.put<EquipmentRecord>(url, this.equipmentForm) : this.http.post<EquipmentRecord>(url, this.equipmentForm);
    request.subscribe({ next: () => { this.saving = false; this.closeModal(); this.load(); }, error: err => { this.saving = false; this.error = this.apiError(err); } });
  }
  removeClient(client: ClientRecord): void {
    if (!client.idClient || !window.confirm(`Delete ${client.prenom} ${client.nom}?`)) return;
    this.http.delete(`${this.baseUrl}/clients/${client.idClient}`).subscribe({ next: () => this.load(), error: err => this.error = this.apiError(err) });
  }
  removeEquipment(item: EquipmentRecord): void {
    if (!item.idEquipement || !window.confirm(`Delete ${item.libelle}?`)) return;
    this.http.delete(`${this.baseUrl}/equipements/${item.idEquipement}`).subscribe({ next: () => this.load(), error: err => this.error = this.apiError(err) });
  }
  closeModal(): void { this.modalOpen = false; this.saving = false; }
  initials(client: ClientRecord): string { return `${client.prenom?.[0] ?? ''}${client.nom?.[0] ?? ''}`.toUpperCase(); }
  private emptyClient(): ClientRecord { return { nom: '', prenom: '', email: '', telephone: '', numPermis: '', dateInscription: new Date().toISOString().slice(0, 10) }; }
  private apiError(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (error.status === 0) return 'Could not reach the backend at localhost:8083. Check that the Docker container is running and that its database connection is configured.';
      return error.error?.message ?? `The request failed (${error.status}). Check unique values and required fields.`;
    }
    return 'Something went wrong. Please try again.';
  }
}
