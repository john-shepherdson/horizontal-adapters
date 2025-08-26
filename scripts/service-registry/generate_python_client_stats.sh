#!/bin/bash
set -e

VERSION="$1"

if [ -z "$VERSION" ]; then
  echo "Usage: $0 <version-tag>"
  exit 1
fi

SPEC_PATH="../../openapi-specs/${VERSION}.json"
OUTPUT_DIR="../../clients/python/service-registry/stats"

echo "Generating Python SDK for version $VERSION using spec $SPEC_PATH"

openapi-generator-cli generate \
  -i "$SPEC_PATH" \
  -g python \
  -o "$OUTPUT_DIR" \
  --global-property apis=ServiceStatistics,supportingFiles,models \
  --additional-properties=packageName=service_registry_python_client_stats,packageVersion="$VERSION"

