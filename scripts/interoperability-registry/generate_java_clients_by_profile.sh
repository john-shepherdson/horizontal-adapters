#!/bin/bash
set -e

SPEC_URL="$1"

if [ -z "$SPEC_URL" ]; then
  echo "Usage: $0 <spec-url>"
  exit 1
fi

OUTPUT_DIR="../../clients/java/interoperability-registry"

echo "Generating Java client using spec: $SPEC_URL"

for PROFILE in "InteroperabilityRecordRead" "InteroperabilityRecordWrite"
do
  ACTION=$(echo $PROFILE | awk '{print tolower($0)}' | sed -e 's/interoperabilityrecord//g')
  echo $ACTION
  openapi-generator-cli generate \
    -i "$SPEC_URL" \
    -g java \
    -o "$OUTPUT_DIR-$ACTION" \
    --global-property apis=$PROFILE,supportingFiles,models \
    --additional-properties=library=webclient,useSpringBoot3=true,artifactId=interoperability-registry-client-$ACTION
done
