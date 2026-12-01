#!/usr/bin/env bash
set -euo pipefail

repo=https://github.com/eloymatos-bot/Prueba_hackathon.git
mkdir -p sources

for branch in database backend frontend; do
  if [[ -d "sources/$branch/.git" ]]; then
    git -C "sources/$branch" pull --ff-only origin "$branch"
  elif [[ -e "sources/$branch" ]]; then
    echo "sources/$branch existe pero no es un clon Git" >&2
    exit 1
  else
    git clone --depth 1 --single-branch --branch "$branch" "$repo" "sources/$branch"
  fi
done
