#!/usr/bin/env bash
# Build the read-only Gen 5 reference database (data/gen5.db) from the PokéAPI CSVs.
#
# Usage (from anywhere):  tools/build-db.sh
#
# Steps: raw import -> schema -> fill -> record build info -> integrity checks.
# The database is built in a temp file and only replaces data/gen5.db if every step succeeds,
# so a failed build never leaves a half-built database behind.

set -euo pipefail   # stop on any error, unset variable, or failure inside a pipe

# Work from the repo root: 01-raw-import.sql uses paths relative to it (pokeapi/data/v2/csv/...).
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

OUT="data/gen5.db"
TMP="data/gen5.db.tmp"
CSV_DIR="pokeapi/data/v2/csv"

# --- Preconditions -----------------------------------------------------------
command -v sqlite3 >/dev/null || { echo "error: sqlite3 is not installed" >&2; exit 1; }
[ -d "$CSV_DIR" ] || { echo "error: $CSV_DIR not found (clone PokéAPI into pokeapi/)" >&2; exit 1; }

mkdir -p data
rm -f "$TMP"
trap 'rm -f "$TMP"' EXIT   # clean up the temp file if anything fails

# --- Build -------------------------------------------------------------------
echo "Building $OUT ..."
# One connection runs all three scripts, so the temp tables in 03 and PRAGMA foreign_keys work.
# -bail stops at the first SQL error instead of carrying on.
cat tools/01-raw-import.sql tools/02-schema.sql tools/03-fill.sql | sqlite3 -bail "$TMP"

# Record which PokéAPI data this build came from (SQL cannot run git, so it is done here).
COMMIT="$(git -C pokeapi rev-parse --short HEAD 2>/dev/null || echo unknown)"
sqlite3 -bail "$TMP" "INSERT INTO build_info (key, value) VALUES ('pokeapi_commit', '$COMMIT');"

# --- Checks ------------------------------------------------------------------
# Every foreign key must point to a real row. foreign_key_check prints one line per broken row.
FK_ERRORS="$(sqlite3 "$TMP" "PRAGMA foreign_key_check;")"
if [ -n "$FK_ERRORS" ]; then
    echo "error: foreign key check failed:" >&2
    echo "$FK_ERRORS" >&2
    exit 1
fi

# Data tests: every query in 04-checks.sql should return zero rows. Skipped until it exists.
if [ -f tools/04-checks.sql ]; then
    CHECK_OUTPUT="$(sqlite3 -bail "$TMP" < tools/04-checks.sql)"
    if [ -n "$CHECK_OUTPUT" ]; then
        echo "error: data checks failed:" >&2
        echo "$CHECK_OUTPUT" >&2
        exit 1
    fi
else
    echo "note: tools/04-checks.sql not found, skipping data checks"
fi

# Drop the raw_* staging tables: they are only needed during the build, and the Java code
# should only ever see the cleaned tables. VACUUM then shrinks the file.
sqlite3 -bail "$TMP" "$(sqlite3 "$TMP" "SELECT group_concat('DROP TABLE ' || name, '; ') || ';' FROM sqlite_master WHERE type = 'table' AND name LIKE 'raw\_%' ESCAPE '\';")"
sqlite3 -bail "$TMP" "VACUUM;"

# --- Publish -----------------------------------------------------------------
mv -f "$TMP" "$OUT"
trap - EXIT

echo "Done: $OUT"
sqlite3 "$OUT" "SELECT '  ' || key || ' = ' || value FROM build_info;"
sqlite3 "$OUT" "SELECT '  pokemon: ' || (SELECT count(*) FROM pokemon) || ', moves: ' || (SELECT count(*) FROM move) || ', items: ' || (SELECT count(*) FROM item);"
