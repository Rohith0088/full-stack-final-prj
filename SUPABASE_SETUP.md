# Supabase Setup Guide for AgriTech

## Overview
Your AgriTech project is now configured to use Supabase for:
- **Frontend**: Authentication, real-time database, storage via Supabase JS client
- **Backend**: PostgreSQL database via direct JDBC connection

## Project Credentials (Configured)
- **URL**: https://dnozhwfmelpiunmvnsab.supabase.co
- **Publishable Key**: sb_publishable_JwoYR2uRxOjwe0WP5SSWtQ_EIZwsZDf
- **Project Ref**: dnozhwfmelpiunmvnsab

## ⚠️ IMPORTANT: Missing PostgreSQL Password

The backend requires your **Supabase PostgreSQL password** to connect.

**Where to find it:**
1. Go to [Supabase Dashboard](https://supabase.com/dashboard)
2. Select your project: `dnozhwfmelpiunmvnsab`
3. Go to **Settings** → **Database** → **Connection Pooler** OR **Database**
4. Copy the **password** from the connection string

**Update the password:**
In `backend-springboot/.env`, replace:
```
SUPABASE_DB_PASSWORD=YOUR-POSTGRES-PASSWORD
```
with your actual password (e.g., `SUPABASE_DB_PASSWORD=abc123XyZ!@#`)

## Step-by-Step Setup

### 1. Update Backend PostgreSQL Password
```bash
# Open backend-springboot/.env and set the actual password
SUPABASE_DB_PASSWORD=<your-actual-password-from-supabase>
```

### 2. Verify Environment Files

**Frontend** (`.env` in project root):
```
REACT_APP_SUPABASE_URL=https://dnozhwfmelpiunmvnsab.supabase.co
REACT_APP_SUPABASE_ANON_KEY=sb_publishable_JwoYR2uRxOjwe0WP5SSWtQ_EIZwsZDf
```

**Backend** (`backend-springboot/.env`):
```
SPRING_PROFILES_ACTIVE=supabase
SUPABASE_DB_URL=jdbc:postgresql://db.dnozhwfmelpiunmvnsab.supabase.co:5432/postgres?sslmode=require
SUPABASE_DB_USERNAME=postgres
SUPABASE_DB_PASSWORD=<your-password>
```

### 3. Run Frontend (Already Running)
```powershell
npm run start:dev
# Runs at http://localhost:3000
```

### 4. Run Backend
First, ensure you have **JDK 17** and **Maven** installed:
```powershell
java -version        # Should show version 17.x.x
mvn -v               # Should show Maven 3.x.x
```

If not installed, see **Appendix: Install Java & Maven** below.

Then start the backend:
```powershell
cd backend-springboot
mvn spring-boot:run
# Runs at http://localhost:5000
```

### 5. Verify Connection
- **Frontend**: http://localhost:3000 (should load)
- **Backend**: http://localhost:5000/actuator/health (should show UP)
- **Supabase Dashboard**: [Check your project](https://supabase.com/dashboard/project/dnozhwfmelpiunmvnsab)

## Supabase CLI Setup (Optional)

If you want to manage Supabase from the command line:

### Install CLI
```powershell
npm install -g supabase
```

### Login & Link Project
```powershell
supabase login
# Follow the prompts to authenticate

supabase link --project-ref dnozhwfmelpiunmvnsab
# Links your local project to the cloud project
```

### Run Migrations (if needed)
```powershell
supabase db push
```

## Troubleshooting

### Backend fails to connect to Supabase DB
**Symptom**: Connection timeout or "Connection refused"

**Solutions:**
1. Verify PostgreSQL password is correct in `.env`
2. Ensure Supabase project is active
3. Check firewall/VPN isn't blocking `db.dnozhwfmelpiunmvnsab.supabase.co:5432`
4. Verify `sslmode=require` in connection string

### Frontend can't authenticate
**Symptom**: Auth fails, "Supabase credentials missing"

**Solution:**
1. Check `.env` has both `REACT_APP_SUPABASE_URL` and `REACT_APP_SUPABASE_ANON_KEY`
2. Restart dev server: `npm run start:dev`
3. Check browser console for errors

### DB schema not visible
**Solution:**
The backend uses Hibernate `ddl-auto: update`, which creates/updates tables automatically from JPA entities. Check:
1. Backend is running and connected
2. Look in Supabase dashboard → Tables to see auto-created schemas

## Next Steps

1. **Update PostgreSQL password** in `backend-springboot/.env`
2. **Start both frontend and backend**
3. **Test Supabase auth** in the app (sign up, login)
4. **Monitor Supabase dashboard** for database activity

## Appendix: Install Java & Maven

### Option 1: Using Chocolatey (Windows)
```powershell
# Install Chocolatey first if needed: https://chocolatey.org/install
choco install temurin17 -y      # JDK 17
choco install maven -y          # Maven
```

### Option 2: Using WinGet (Windows 11+)
```powershell
winget install Eclipse.Adoptium.Temurin.17.JDK
winget install Apache.Maven
```

### Option 3: Manual Download
- **JDK 17**: https://adoptium.net/temurin/
- **Maven**: https://maven.apache.org/download.cgi

After installation, verify:
```powershell
java -version
mvn -v
```

## References
- [Supabase Dashboard](https://supabase.com/dashboard)
- [Supabase Docs](https://supabase.com/docs)
- [Supabase JS Client](https://supabase.com/docs/reference/javascript)
- [Spring Boot + PostgreSQL](https://spring.io/guides/gs/relational-data-access/)
