# OpenAPI Client Generation Scripts

This directory contains scripts to generate language-specific SDK clients (e.g., Python, Java) from versioned OpenAPI specifications for the **Service Catalogue's**:

- `service-registry`
- `interoperability-registry`

## Requirements

- `openapi-generator-cli` must be installed and available in your path.

## OpenAPI Specs

Versioned OpenAPI files live in the `../openapi-specs/` directory, named like `5.1.0.json`, etc.

## Usage

Run the scripts by passing the desired version (must match a file in `openapi-specs/`):

### Example - Generate Java Client for Service Registry

```bash
./generate_java_client.sh 5.1.0
