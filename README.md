# Patient Feedback Box

COSC 32133 / BECS 32263 Full-Stack Software Development - Lab Sheet 13

- Name: A. P. D. C. Pathirana
- Student ID: PS/2022/173
- Date: 25 December 2026

## Run with Docker

```powershell
docker compose up --build -d
```

Open http://localhost:3000.

## Run JUnit tests

```powershell
cd backend
.\..\apache-maven-3.9.11\bin\mvn.cmd test
```

## Run Selenium tests

```powershell
cd e2e-tests
.\..\apache-maven-3.9.11\bin\mvn.cmd test -Dheadless=true
```
