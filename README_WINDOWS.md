
# Windows quick start

## Option A — If you have Gradle installed
1. Open PowerShell in the project folder.
2. Run:
   ```powershell
   gradle clean test jacocoTestReport
   ```
3. Reports:
   - `build/reports/tests/test/index.html`
   - `build/reports/jacoco/test/html/index.html`

## Option B — One‑click runner
Double‑click `run_tests.bat`.
- If Gradle is on PATH → it runs tests and builds coverage.
- If Gradle is missing → it shows the commands to install Gradle via Chocolatey:

```powershell
choco install gradle -y
```

Then re‑run `run_tests.bat`.

## Prefer Gradle Wrapper?
Create it locally once:
```powershell
gradle wrapper
```
This adds `gradlew`, `gradlew.bat`, and `gradle/wrapper/*` so anyone can run:
```powershell
.\gradlew.bat clean test jacocoTestReport
```
