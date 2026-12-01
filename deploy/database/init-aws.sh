#!/usr/bin/env bash
set -euo pipefail

sqlcmd=/opt/mssql-tools18/bin/sqlcmd
until "$sqlcmd" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -C -b -Q 'SELECT 1' -o /dev/null; do
  sleep 5
done

exists="$("$sqlcmd" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -C -b -h -1 -W -Q "SET NOCOUNT ON; SELECT CASE WHEN DB_ID(N'HackathonPractice') IS NULL THEN 0 ELSE 1 END" | tr -d '[:space:]')"
if [[ "$exists" == "1" ]]; then
  echo 'HackathonPractice ya existe; se conservan los datos.'
  exit 0
fi

"$sqlcmd" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -C -b -i /docker-init/sql/sqlhackathon.sql
if [[ "${SEED_DEMO_DATA:-false}" == "true" ]]; then
  "$sqlcmd" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -C -b -i /docker-init/sql/INSERT.SQL
fi
