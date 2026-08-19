#!/bin/sh
# Maven Wrapper startup script
set -eu

MAVEN_USER_HOME="${MAVEN_USER_HOME:-$HOME/.m2}"
MAVEN_OPTS="${MAVEN_OPTS:--Xmx512m}"

# Parse distributionUrl
while IFS="=" read -r key value; do
  case "${key-}" in
  distributionUrl) distributionUrl="${value-}" ;;
  esac
done <"${0%/*}/.mvn/wrapper/maven-wrapper.properties"

# Strip leading/trailing whitespace
distributionUrl=$(echo "$distributionUrl" | tr -d '[:space:]')

MAVEN_HOME="${MAVEN_USER_HOME}/wrapper/dists/apache-maven-3.9.9"
MAVEN_BIN="${MAVEN_HOME}/bin/mvn"

if [ ! -x "${MAVEN_BIN}" ]; then
  echo "Downloading Maven 3.9.9 to ${MAVEN_HOME}..."
  TMP_DIR=$(mktemp -d)
  trap 'rm -rf "${TMP_DIR}"' EXIT INT TERM
  ZIP_FILE="${TMP_DIR}/maven.zip"
  curl -fsSL -o "${ZIP_FILE}" "${distributionUrl}"
  mkdir -p "${MAVEN_HOME}"
  unzip -q -o "${ZIP_FILE}" -d "${TMP_DIR}"
  # Move extracted contents (apache-maven-3.9.9/*) into MAVEN_HOME
  mv "${TMP_DIR}"/apache-maven-3.9.9/* "${MAVEN_HOME}/"
fi

exec "${MAVEN_BIN}" "$@"
