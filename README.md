# Horizontal Adapters – Service Catalogue Clients

This repository provides example client libraries for interacting with the **Service Catalogue** components:

- **Service Registry**
- **Interoperability Registry**

---

## Generate Clients in Any Language

Client libraries can be generated using the [OpenAPI Generator](https://openapi-generator.tech/).  
It is a CLI tool that allows quick generation of client SDKs from OpenAPI specification documents.

The Service Catalogue exposes an **OpenAPI v3.1** document at: [/api/api-docs/resource-catalogue]()


By providing this URL to the generator, you can create client libraries in any supported language.

---

## Prerequisites

Before generating clients, ensure you have:

- **OpenAPI Generator CLI** (see installation steps below)
- Network access to the Service Catalogue’s API endpoint

---

## Usage

### 1. Install OpenAPI Generator CLI
Follow the installation guide in the [official documentation](https://openapi-generator.tech/docs/installation).

### 2. Generate a Client

For example, to generate a **Java** client:

```bash
openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g java \
  -o "$OUTPUT_DIR"
```

---

## Examples

### Java (Spring WebClient)

1. Generate the client: 
  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g java \
  -o "$OUTPUT_DIR" \
  --additional-properties=library=webclient,useSpringBoot3=true,artifactId=service-registry-client
```
2. Add it to your project (Maven or Gradle).
3. Use it in your Spring Boot service:
```java
import org.openapitools.client.ApiClient;
import org.openapitools.client.api.ResourceApi;

public class Example {
public static void main(String[] args) {
ApiClient apiClient = new ApiClient();
apiClient.setBasePath("https://your-service-catalogue-url");

        ResourceApi resourceApi = new ResourceApi(apiClient);

        // Example call
        var resources = resourceApi.getAllResources();
        resources.forEach(r -> System.out.println(r.getName()));
    }
}
```

### Python
1. Generate the client:
  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g python \
  -o "$OUTPUT_DIR" \
  --additional-properties=packageName=service_registry_client
```
2. Install it using pip: `pip install ./service_registry_client`
3. Use it in your project:
```python
from service_registry_client import ApiClient, Configuration
from service_registry_client.api import resource_api

config = Configuration(host="https://your-service-catalogue-url")

with ApiClient(config) as api_client:
    api_instance = resource_api.ResourceApi(api_client)
    resources = api_instance.get_all_resources()
    for r in resources:
        print(r.name)
```