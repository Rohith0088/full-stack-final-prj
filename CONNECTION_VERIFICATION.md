# Supabase Connection Verification Report

## ✅ Current Status

### Frontend: ✅ RUNNING
- **URL**: http://localhost:3000
- **Status**: HTTP 200 (OK)
- **Supabase Config**: ✅ Set in `.env`

### Backend: ❌ BLOCKED
- **Status**: Maven & Java 17 not installed
- **Required**: JDK 17 + Maven 3.8+
- **Action**: Install both (see below)

### Database: ✅ CONFIGURED
- **Host**: db.dnozhwfmelpiunmvnsab.supabase.co
- **Username**: postgres
- **Password**: ✅ Set in `.env`
- **Connection**: Not tested yet (need backend running)

---

## 🚀 Install Java 17 & Maven

### Option 1: WinGet (Windows 11+) — FASTEST
Open PowerShell and run:

```powershell
# Install JDK 17 (Eclipse Temurin)
winget install Eclipse.Adoptium.Temurin.17.JDK

# Install Apache Maven
winget install Apache.Maven
```

Then **restart PowerShell** and verify:
```powershell
java -version
mvn -v
```

### Option 2: Chocolatey
If you have Chocolatey installed:
```powershell
choco install temurin17 -y
choco install maven -y
```

### Option 3: Manual Download
1. **JDK 17**: https://adoptium.net/temurin/
   - Download "OpenJDK 17 (LTS)"
   - Run installer, accept defaults
   - Add to PATH (installer should do this)

2. **Maven**: https://maven.apache.org/download.cgi
   - Download binary zip
   - Extract to a folder (e.g., `C:\tools\maven`)
   - Add to PATH: `C:\tools\maven\bin`

3. Restart PowerShell and verify:
```powershell
java -version
mvn -v
```

---

## ✅ Test Supabase Connection After Installing Java

### 1. Verify Java & Maven
```powershell
java -version      # Should show: openjdk version "17.x.x"
mvn -v             # Should show: Apache Maven 3.x.x
```

### 2. Build the backend
```powershell
cd backend-springboot
mvn clean install -DskipTests
# This downloads dependencies and compiles the backend
```

### 3. Start the backend
```powershell
mvn spring-boot:run
# You should see: "Started AgritectApplication in X seconds"
# Backend runs at http://localhost:5000
```

### 4. Test the connection
```powershell
# In another terminal:
curl http://localhost:5000/actuator/health
# Should return: {"status":"UP"}

curl http://localhost:5000/api/auth/me
# If authenticated, returns user info or 401 if not logged in
```

### 5. Verify Supabase in frontend
Open browser console (F12) and check:
- No errors about "Supabase credentials missing"
- Network tab shows requests to `dnozhwfmelpiunmvnsab.supabase.co` ✅

---

## 🔍 Detailed Connection Test

Once backend is running, run this PowerShell script to verify all connections:

```powershell
# Backend health
try {
  $health = Invoke-WebRequest -Uri "http://localhost:5000/actuator/health" -UseBasicParsing
  Write-Host "✅ Backend: $($health.StatusCode) - Connected to Supabase"
} catch {
  Write-Host "❌ Backend: Cannot connect. Check logs above."
}

# Frontend
try {
  $frontend = Invoke-WebRequest -Uri "http://localhost:3000" -UseBasicParsing
  Write-Host "✅ Frontend: $($frontend.StatusCode) - Running"
} catch {
  Write-Host "❌ Frontend: Not responding"
}

# Supabase API (check internet connectivity)
try {
  $supabase = Invoke-WebRequest -Uri "https://dnozhwfmelpiunmvnsab.supabase.co/rest/v1/" -UseBasicParsing
  Write-Host "✅ Supabase: Reachable"
} catch {
  Write-Host "⚠️  Supabase: Cannot reach (check internet/firewall)"
}
```

---

## Next Steps

1. **Install Java 17 & Maven** using option 1 (WinGet) — takes 5 minutes
2. **Restart VS Code** (or PowerShell) after installation
3. **Run backend**: `cd backend-springboot && mvn spring-boot:run`
4. **Test endpoints** using the curl commands above or visit:
   - Frontend: http://localhost:3000
   - Backend Health: http://localhost:5000/actuator/health

---

## Troubleshooting

### "Java not found after install"
- Close and reopen PowerShell
- Check PATH: `$env:PATH -split ';'` (should include JDK bin folder)
- Restart computer if needed

### "Backend fails to connect to Supabase"
- Check password in `backend-springboot/.env` matches Supabase
- Verify internet connection
- Check firewall isn't blocking `db.dnozhwfmelpiunmvnsab.supabase.co:5432`

### Dependencies won't download
- Check internet connection
- Try: `mvn clean`
- Delete `~/.m2/repository` if corrupted

---

## Credentials Summary

✅ **Frontend (.env)**
```
REACT_APP_SUPABASE_URL=https://dnozhwfmelpiunmvnsab.supabase.co
REACT_APP_SUPABASE_ANON_KEY=sb_publishable_JwoYR2uRxOjwe0WP5SSWtQ_EIZwsZDf
```

✅ **Backend (backend-springboot/.env)**
```
SPRING_PROFILES_ACTIVE=supabase
SUPABASE_DB_URL=jdbc:postgresql://db.dnozhwfmelpiunmvnsab.supabase.co:5432/postgres?sslmode=require
SUPABASE_DB_USERNAME=postgres
SUPABASE_DB_PASSWORD=YadaRohit12@#
```

All credentials are **configured and ready**.
