#!/bin/bash
set -e

SPEC_URL="$1"

if [ -z "$SPEC_URL" ]; then
  echo "Usage: $0 <spec-url>"
  exit 1
fi

OUTPUT_DIR="../../clients/java/interoperability-registry"

echo "Generating Java client using spec: $SPEC_URL"

openapi-generator-cli generate \
  -i "$SPEC_URL" \
  -g java \
  -o "$OUTPUT_DIR" \
  --global-property apis=InteroperabilityRecord,supportingFiles,models \
  --additional-properties=library=webclient,useSpringBoot3=true,artifactId=interoperability-registry-client
