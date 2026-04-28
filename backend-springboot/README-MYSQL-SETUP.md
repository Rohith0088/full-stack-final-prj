# MySQL setup for AgriTech backend (Spring Boot)

Step-by-step (Windows / VS Code) — quick route using Docker (recommended):

1) Prerequisites
   - Install Docker Desktop and start it.
   - In VS Code open this workspace.

2) Start the database with Docker Compose
   - From the project root run:

```powershell
docker compose up -d
```

   - This creates a MySQL 8 container and phpMyAdmin on port `8081`.
   - The database `agritech` is initialized using `schema-mysql.sql`.

3) Configure backend to use Docker DB
   - Copy `backend-springboot/.env.example` to `backend-springboot/.env` and set `DB_HOST=db` (the docker service name) or keep `localhost` if you run MySQL locally.
   - Example for docker-compose usage: set `DB_HOST=db`.

4) Run backend
   - If you have JDK 17 and Maven installed:

```powershell
cd backend-springboot
mvn spring-boot:run
```

   - If you do not have Maven installed but have Docker, you can build and run the Spring Boot jar inside Docker or use the Maven wrapper (not included).

5) Verify
   - Frontend runs at `http://localhost:3000` (already started).
   - Backend runs on `http://localhost:5000` (default server.port). Confirm endpoints such as `/actuator/health` or controllers.
   - Access phpMyAdmin at `http://localhost:8081` (user: `root`, password: `Siddhu`).

Notes, problems & fixes
- If `mvn` is not found: install Maven or run Spring Boot from an IDE. See below for installers.
- If the DB connection fails: ensure `DB_HOST` points to the running DB (`db` for docker-compose) and credentials match.
- If schema isn't applied: check `schema-mysql.sql` location and the Docker volume mount (docker-compose mounts it at container init path).

Installers (Windows)
- Install JDK 17: use AdoptOpenJDK/Temurin or `winget install Eclipse.Adoptium.Temurin.17.JDK`.
- Install Maven: `winget install Apache.Maven` or use Chocolatey `choco install maven -y`.

If you'd like, I can:
- create a VS Code `launch` / `tasks.json` to run the backend and docker-compose from the editor
- create a small `.env` for you and start the Docker containers now
