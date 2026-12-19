# Contributing to SETU

## Branch Naming

- `main` — always deployable, protected, no direct pushes
- `dev` — integration branch, merge feature branches here first
- `feature/<module-name>` — e.g. `feature/attendance-checkin`, `feature/employee-crud`
- `fix/<short-description>` — for bug fixes

**Flow:** branch off `dev` → work → open a Pull Request back into `dev` → at least one teammate reviews before merging → `dev` merges into `main` at each milestone (25%/50%/75%/100%).

## Commit Messages

Keep them short and specific:
```
feat: add employee check-in endpoint
fix: correct RBAC check on salary endpoint
docs: update build guide step 7
```

## Module Ownership (maps to the Build Guide's 26 steps)

| Team member role | Owns | Build Guide steps |
|---|---|---|
| Team Lead | Repo structure, merging, integration, timeline | All — oversight |
| Backend Dev 1 | `backend/security`, `backend/controller` + `service` for Auth, Employee, Attendance, Inventory | Steps 3–8 |
| Backend Dev 2 | `backend/controller` + `service` for Quality, Salary, Trade Log, Leave, Compliance, Machine | Steps 9–14 |
| Frontend Dev 1 | `frontend/pages/Auth`, `Worker`, `Quality` dashboards, shared `components/` | Steps 6–14 (paired with backend) |
| Frontend Dev 2 | `frontend/pages/CEO`, `Manager`, `HR` dashboards, charts | Steps 6–14 (paired with backend) |
| AI / Data + QA | AI Assistant service, Factory Health Score, Reports & Analytics, all tests | Steps 15–18, 24 |

**Golden rule:** pair one backend + one frontend dev on the same module in the same week (e.g. both build "Attendance" together) rather than backend finishing everything before frontend starts.

## Before Every Pull Request

- [ ] Does it still build? (`./mvnw clean install` for backend, `npm run build` for frontend)
- [ ] Did you add/update a role check (`@PreAuthorize`) if this touches sensitive data?
- [ ] Did you avoid committing `application.properties` or `.env`?
- [ ] Did you update `docs/` if this changes the module scope?

## Getting Unblocked

If you're stuck on which step comes next, check `docs/Build-Guide.md` — every module has a "Next Step" pointer telling you exactly where to go once it's working.
