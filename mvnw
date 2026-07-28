#!/usr/bin/env sh
# Maven Wrapper (minimal)
# Downloads the Takari Maven Wrapper JAR if missing and runs it.
set -e
PRG="$0"
PRGDIR=`dirname "$PRG"`
WRAPPER_JAR="$PRGDIR/.mvn/wrapper/maven-wrapper.jar"
TAKARI_URL="https://repo1.maven.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper.jar"

if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Maven Wrapper JAR not found at $WRAPPER_JAR"
  echo "Attempting to download from $TAKARI_URL"
  mkdir -p "`dirname "$WRAPPER_JAR"`"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL -o "$WRAPPER_JAR" "$TAKARI_URL" || { echo "Failed to download with curl"; exit 1; }
  elif command -v wget >/dev/null 2>&1; then
    wget -q -O "$WRAPPER_JAR" "$TAKARI_URL" || { echo "Failed to download with wget"; exit 1; }
  else
    echo "Please install curl or wget, or run the Windows wrapper 'mvnw.cmd'";
    exit 1
  fi
fi

exec java -jar "$WRAPPER_JAR" "$@"

