# GrowWithPet

GrowWithPet is a React/Vite frontend and Spring Boot backend project backed by MariaDB.

## Project Structure

```text
.
├── backend/              # Spring Boot API server
│   ├── src/
│   ├── gradle/
│   ├── Dockerfile
│   └── build.gradle
├── frontend/             # React + Vite client
│   ├── public/
│   ├── src/
│   ├── Dockerfile
│   └── package.json
├── database/
│   └── sql/              # Database notes and SQL references
├── docs/
│   ├── assets/           # Original/reference assets
│   ├── diagrams/         # Diagrams and exported images
│   ├── planning/         # Planning documents
│   └── testing/          # Standalone test HTML files
└── docker-compose.yml
```

## Run With Docker

```powershell
docker compose up --build
```

Open the app at `http://localhost:5173`.
