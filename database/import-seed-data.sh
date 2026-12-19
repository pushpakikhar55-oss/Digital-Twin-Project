#!/bin/bash
# SETU — Seed Data Import Script
#
# Usage:
#   chmod +x import-seed-data.sh
#   ./import-seed-data.sh "mongodb://localhost:27017/setu"
#
# Replace the connection string with your Atlas URI if using Option A
# from README.md. Requires mongoimport (MongoDB Database Tools).

if [ -z "$1" ]; then
  echo "Usage: ./import-seed-data.sh <mongodb-connection-uri>"
  exit 1
fi

URI=$1
DIR="$(dirname "$0")/seed-data"

echo "Importing into: $URI"

mongoimport --uri="$URI" --collection=factories --file="$DIR/factories.json" --jsonArray
mongoimport --uri="$URI" --collection=employees --file="$DIR/employees.json" --jsonArray
mongoimport --uri="$URI" --collection=attendance --file="$DIR/attendance.json" --jsonArray
mongoimport --uri="$URI" --collection=inventory --file="$DIR/inventory.json" --jsonArray
mongoimport --uri="$URI" --collection=transactions --file="$DIR/transactions.json" --jsonArray
mongoimport --uri="$URI" --collection=qualityBatches --file="$DIR/qualityBatches.json" --jsonArray
mongoimport --uri="$URI" --collection=machines --file="$DIR/machines.json" --jsonArray

echo "Done. Open MongoDB Compass to browse the imported collections."
