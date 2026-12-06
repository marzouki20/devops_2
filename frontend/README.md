# AutoLoc Angular frontend

Small Angular dashboard for the backend's **clients** and **equipment** CRUD APIs.
It supports listing, searching, creating, editing, and deleting records.

## Run locally

1. Start the database, backend, and containerized frontend from the project root with `sudo docker compose up --build -d`.
2. From this directory, install dependencies and start Angular:

   ```sh
   npm install
   npm start
   ```

3. Open <http://localhost:8082> for the Dockerized frontend, or <http://localhost:4200> when running the Angular dev server.

The frontend calls `http://localhost:8081/api/api/clients` and
`http://localhost:8081/api/api/equipements`, matching the suggested Docker port
mapping `-p 8081:8086`. The doubled `/api` comes from the backend's `/api`
servlet context path and each controller's `/api/...` mapping.
The backend CORS config allows the Angular dev server at `http://localhost:4200`.

The client and equipment list relationships are omitted from JSON responses so
the frontend receives simple records rather than recursive entity graphs.
