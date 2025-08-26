#!/bin/bash
set -e

VERSION="$1"

if [ -z "$VERSION" ]; then
  echo "Usage: $0 <version-tag>"
  exit 1
fi

SPEC_PATH="../../openapi-specs/${VERSION}.json"
OUTPUT_DIR="../../clients/java/interoperability-registry/write"

echo "Generating Java SDK for version $VERSION using spec $SPEC_PATH"

openapi-generator-cli generate \
  -i "$SPEC_PATH" \
  -g java \
  -o "$OUTPUT_DIR" \
  --global-property apis=InteroperabilityRecordWrite,supportingFiles,models \
  --additional-properties=library=webclient,useSpringBoot3=true,artifactId=interoperability-registry-java-client-write,artifactVersion="$VERSION"
