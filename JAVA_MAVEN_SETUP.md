# Manual Java 17 + Maven Setup for AgriTech

## Option 1: Download & Extract (Manual Setup) — 10 minutes

### Step 1: Download JDK 17
1. Go to https://adoptium.net/temurin/releases/?version=17
2. Select **OpenJDK 17** 
3. Download **Windows x64 Installer** (`.msi` file)
4. Run the installer, accept defaults
5. **Check "Add to PATH"** during installation
6. Click Finish

### Step 2: Download Maven
1. Go to https://maven.apache.org/download.cgi
2. Download **Binary zip archive** (e.g., `apache-maven-3.9.x-bin.zip`)
3. Extract to `C:\tools\maven` (create folder if needed)
4. Add to PATH manually (see Step 3)

### Step 3: Add Maven to PATH (Windows)
1. Press `Win + X` → Select **System**
2. Click **Advanced system settings**
3. Click **Environment Variables**
4. Under **User variables**, click **New**
   - Variable name: `M2_HOME`
   - Variable value: `C:\tools\maven`
5. Click **OK**
6. Find **Path** in User variables, click **Edit**
7. Click **New**, paste: `C:\tools\maven\bin`
8. Click **OK, OK, OK**

### Step 4: Verify Installation
Close and reopen **PowerShell**, then run:
```powershell
java -version
mvn -v
```

Should show:
```
openjdk version "17.x.x" 2024-...
Apache Maven 3.9.x
```

---

## Option 2: Run from IDE (If using VS Code)

VS Code with **Extension Pack for Java** can compile and run without Maven.

1. Install: **Extension Pack for Java** (Microsoft)
2. Open `backend-springboot` folder in VS Code
3. Right-click on `AgritectApplication.java`
4. Select **Run Java**

---

## Option 3: Use Docker (If installed)

Build and run backend in Docker container:

```powershell
cd backend-springboot

# Build
docker build -t agritech-backend .

# Run (connects to Supabase)
docker run -p 5000:5000 --env-file ../.env agritech-backend
```

**Requires Docker Desktop** installed and running.

---

## After Installation: Start Backend

Once Java and Maven are in PATH:

```powershell
cd backend-springboot

# Download dependencies (first time only)
mvn clean install -DskipTests

# Start backend
mvn spring-boot:run

# You should see:
# - Started AgritectApplication in X seconds
# - Backend at http://localhost:5000
```

Test the connection:
```powershell
# In another terminal
curl http://localhost:5000/actuator/health
# Should return: {"status":"UP"}
```

---

## What I Couldn't Do

- ❌ Chocolatey install failed (permission/lock issue)
- ❌ WinGet timeout (network issue)
- ☑️ Java found at `C:\Program Files\Java\latest`, but not in PATH

## What You Need to Do

**Choose one:**
1. **Manual download** (Option 1 above) — easiest, 10 minutes
2. **VS Code + Java Extension** (Option 2) — if you prefer GUI
3. **Docker** (Option 3) — if Docker is installed

---

## Troubleshooting

### "mvn is still not recognized"
- Verify Maven folder exists: `C:\tools\maven\bin`
- Check PATH: Open PowerShell, run `$env:PATH`
- Should contain `C:\tools\maven\bin`
- Close and reopen PowerShell after adding to PATH

### "Cannot find Java"
- Check: `C:\Program Files\Java\latest` exists
- If doesn't work, install JDK 17 manually from https://adoptium.net

### "Still seeing errors"
- Try Option 2 (VS Code Extension)
- Or Option 3 (Docker)

Most reliable: **Manual download (Option 1)** takes 10 minutes.
