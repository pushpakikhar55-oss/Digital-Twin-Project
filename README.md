# SETU — Unified Factory Management System

A role-based factory management platform (CEO / Manager / HR / Quality / Worker) with an integrated, role-aware AI assistant.

**Stack:** Java 17 + Spring Boot (backend) · MongoDB (database) · React + Vite (frontend)

---

## Repo Structure

```
setu/
├── backend/     Spring Boot REST API (Java)
├── frontend/    React dashboard (JavaScript)
├── docs/        Planning docs: modules, security plan, build guide, etc.
└── CONTRIBUTING.md   Team conventions, branch naming, module ownership
```

## Getting Started — Backend

```bash
cd backend
# 1. Copy the template and fill in your own local MongoDB URI + JWT secret
cp src/main/resources/application.properties.example src/main/resources/application.properties
# 2. Run it
./mvnw spring-boot:run
```
Backend runs at `http://localhost:8080`.

## Getting Started — Frontend

```bash
cd frontend
npm install
npm run dev
```
Frontend runs at `http://localhost:5173`.

## Before You Start Coding

1. Read `CONTRIBUTING.md` — it has the branch naming convention and who owns which folder.
2. Read `docs/` — especially `Build-Guide.md`, which lists the 26 steps in build order. **Don't skip ahead of Step 4 (Auth & RBAC)** — everything else depends on it.
3. Create your feature branch: `git checkout -b feature/your-module-name`
4. Never commit `application.properties` (real secrets) or `.env` files — they're already in `.gitignore`.

## Team

| Role | Folder(s) owned |
|---|---|
| Team Lead | Whole repo — integration, merging, timeline |
| Backend Devs (x2) | `backend/` |
| Frontend Devs (x2) | `frontend/` |
| AI / Data + QA | `backend/service` (AI Assistant, Health Score), tests, `docs/` |

See `CONTRIBUTING.md` for full detail.
