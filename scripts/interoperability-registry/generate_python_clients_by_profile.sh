#!/bin/bash
set -e

SPEC_URL="$1"

if [ -z "$SPEC_URL" ]; then
  echo "Usage: $0 <spec-url>"
  exit 1
fi

OUTPUT_DIR="../../clients/python/interoperability-registry"

echo "Generating Python client using spec: $SPEC_URL"

for PROFILE in "InteroperabilityRecordRead" "InteroperabilityRecordWrite"
do
  ACTION=$(echo $PROFILE | awk '{print tolower($0)}' | sed -e 's/interoperabilityrecord//g')
  echo $ACTION
  openapi-generator-cli generate \
    -i "$SPEC_URL" \
    -g python \
    -o "$OUTPUT_DIR-$ACTION" \
    --global-property apis=$PROFILE,supportingFiles,models \
    --additional-properties=packageName=interoperability_registry_client_$ACTION
done

# Fix license name (TODO: remove when spec is fixed)
FILE="$OUTPUT_DIR/pyproject.toml"
sed -i 's/^license = .*/license = "Apache-2.0"/' $FILE
