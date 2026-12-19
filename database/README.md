# SETU — Database

MongoDB isn't source code, so there's no "backend-style" folder of files that runs it — it's a separate service your backend connects to. This folder holds everything database-related that a repo *can* meaningfully contain: the schema reference, and sample data to develop against.

## Setting Up MongoDB (pick one)

### Option A — MongoDB Atlas (recommended, no install needed)
1. Go to mongodb.com/cloud/atlas and create a free account.
2. Create a free-tier (M0) cluster.
3. Under **Database Access**, create a username/password.
4. Under **Network Access**, add your current IP (or `0.0.0.0/0` for development only — never in production).
5. Click **Connect → Drivers**, copy the connection string, and paste it into `backend/src/main/resources/application.properties` as `spring.data.mongodb.uri`.

### Option B — Local MongoDB
1. Download MongoDB Community Server from mongodb.com/try/download/community and install it.
2. It runs automatically at `mongodb://localhost:27017`.
3. Use that as your `spring.data.mongodb.uri` in `application.properties` — this is already the default in `application.properties.example`.

## What's in This Folder

| File | Purpose |
|---|---|
| `schema-reference.md` | The 11 collections and their fields, in one place |
| `seed-data/*.json` | Sample records for each collection, so the team has real data to develop against immediately |
| `import-seed-data.sh` | One command to load all the sample data into your database |

## Loading the Sample Data

Requires `mongoimport` (comes bundled with MongoDB Community Server, or install separately via MongoDB Database Tools).

```bash
cd database
chmod +x import-seed-data.sh
./import-seed-data.sh "mongodb://localhost:27017/setu"
```

Replace the connection string with your Atlas URI if you're using Option A.

## Viewing Your Data

**MongoDB Compass** (free GUI tool, mongodb.com/products/compass) — connect using the same URI, and you can browse every collection visually instead of only through code. Recommended for everyone on the team, not just backend devs.
