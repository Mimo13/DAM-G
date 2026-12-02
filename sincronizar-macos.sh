#!/usr/bin/env bash
set -Eeuo pipefail

PROJECT_ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
REPOSITORY_URL="https://github.com/Mimo13/DAM-G.git"
BRANCH="main"

for command_name in git rsync; do
    if ! command -v "$command_name" >/dev/null 2>&1; then
        printf 'Error: no se encontró el comando necesario: %s\n' "$command_name" >&2
        exit 1
    fi
done

if [[ ! -d "$PROJECT_ROOT/src" ]]; then
    printf 'Error: no se encontró la carpeta src en %s\n' "$PROJECT_ROOT" >&2
    exit 1
fi

WORK_ROOT="$(mktemp -d "${TMPDIR:-/tmp}/dam-g-sync.XXXXXX")"
trap 'rm -rf "$WORK_ROOT"' EXIT
CHECKOUT="$WORK_ROOT/repository"

printf 'Clonando la rama %s...\n' "$BRANCH"
git clone --quiet --single-branch --branch "$BRANCH" "$REPOSITORY_URL" "$CHECKOUT"

printf 'Copiando archivos del proyecto...\n'
rsync -a \
    --exclude='/.git/' \
    --exclude='/.venv/' \
    --exclude='/venv/' \
    --exclude='/bin/' \
    --exclude='/target/' \
    --exclude='/build/' \
    --exclude='/node_modules/' \
    --exclude='/__pycache__/' \
    --exclude='*.class' \
    --exclude='*.pyc' \
    --exclude='*.pdf' \
    --exclude='.DS_Store' \
    "$PROJECT_ROOT/" "$CHECKOUT/"

git -C "$CHECKOUT" add --all
if git -C "$CHECKOUT" diff --cached --quiet; then
    printf 'No hay cambios que subir.\n'
    exit 0
fi

git -C "$CHECKOUT" commit -m "Sincroniza proyecto"
git -C "$CHECKOUT" push origin "$BRANCH"
printf 'Sincronización completada correctamente.\n'
