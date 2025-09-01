#!/bin/bash
set -e

SPEC_URL="$1"

if [ -z "$SPEC_URL" ]; then
  echo "Usage: $0 <spec-url>"
  exit 1
fi

OUTPUT_DIR="../../clients/python/interoperability-registry"

echo "Generating Python client using spec: $SPEC_URL"

openapi-generator-cli generate \
  -i "$SPEC_URL" \
  -g python \
  -o "$OUTPUT_DIR" \
  --global-property apis=interoperability_record,supportingFiles,models \
  --additional-properties=packageName=interoperability_registry_client

