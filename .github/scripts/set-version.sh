#!/usr/bin/env bash
# Sets the version of the library, in every module. Used by the release workflow; works locally too:
# .github/scripts/set-version.sh 6.2.0
set -euo pipefail

version=${1:?usage: set-version.sh <version>}
cd "$(dirname "$0")/../.."

./mvnw -B -ntp -q versions:set -DnewVersion="$version" -DgenerateBackupPoms=false
