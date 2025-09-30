<div align="center">
  <img src='https://eosc.eu/wp-content/uploads/2024/02/EOSC-Beyond-logo.png'></img>
</div>

# Horizontal Adapters – Service Catalogue Clients

---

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

Before generating clients, make sure you have:

- **OpenAPI Generator CLI** – [installation guide](https://openapi-generator.tech/docs/installation)
- Network access to the Service Catalogue’s API endpoint

---

## Usage

To simplify client generation, this repository includes ready-to-use **shell scripts** for both **Java** and **Python**
clients, covering the:

- **Service Registry**
- **Interoperability Registry**

### Running the Scripts

Pass the URL of the Service Catalogue OpenAPI specification as an argument. For example:

1. Service Registry
  ```bash
  cd scripts/service-registry
  sh ./generate_java_client.sh https://example.com/api/api-docs/resource-catalogue
  sh ./generate_python_client.sh https://example.com/api/api-docs/resource-catalogue
  ```

2. Interoperability Registry
  ```bash
  cd scripts/interoperability-registry
  sh ./generate_java_client.sh https://example.com/api/api-docs/resource-catalogue
  sh ./generate_python_client.sh https://example.com/api/api-docs/resource-catalogue
  ```

---

## Examples

### Java (Spring WebClient)

1. Generate the Service Registry client:

  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g java \
  -o "$OUTPUT_DIR" \
  --global-property apis=Service,supportingFiles,models \
  --additional-properties=library=webclient,useSpringBoot3=true,artifactId=service-registry-client
```

2. Generate the Interoperability Registry client:

  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g java \
  -o "$OUTPUT_DIR" \
  --global-property apis=InteroperabilityRecord,supportingFiles,models \
  --additional-properties=library=webclient,useSpringBoot3=true,artifactId=interoperability-registry-client
```

3. Add both to your project (Maven or Gradle).
4. Use them:

```java
import org.openapitools.client.ApiClient;
import org.openapitools.client.api.InteroperabilityRecordApi;
import org.openapitools.client.api.ServiceApi;
import org.openapitools.client.model.InteroperabilityRecord;
import org.openapitools.client.model.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    private static final Logger logger = LoggerFactory.getLogger(DemoApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        ApiClient client = new ApiClient();
        client.setBasePath("https://dev.providers.sandbox.eosc-beyond.eu/api");

        // test service-registry client
        ServiceApi serviceApi = new ServiceApi(client);
        Service service = serviceApi.getService("21.T15999", "IedTut", "eosc")
                .block();
        logger.info("Successfully returned Service with id '{}' and name '{}'",
                service.getId(), service.getName());


        // test interoperability-registry client
        InteroperabilityRecordApi interoperabilityRecordApi = new InteroperabilityRecordApi(client);
        InteroperabilityRecord record =
                interoperabilityRecordApi.getInteroperabilityRecord("21.T15999", "E0Pkpi", "eosc")
                        .block();
        logger.info("Successfully returned Interoperability Record with id '{}' and title '{}'",
                record.getId(), record.getTitle());
    }
}
```

### Python

1. Generate the Service Registry client:

  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g python \
  -o "$OUTPUT_DIR" \
  --global-property apis=service,supportingFiles,models \
  --additional-properties=packageName=service_registry_client
```

2. Generate the Interoperability Registry client:

  ```bash
  openapi-generator-cli generate \
  -i "https://$BASE_URL/api/api-docs/resource-catalogue" \
  -g python \
  -o "$OUTPUT_DIR" \
  --global-property apis=interoperability_record,supportingFiles,models \
  --additional-properties=packageName=interoperability_registry_client
```

3. Install them using pip: 
  ```bash
  pip install ./service_registry
  pip install ./interoperability_registry
  ```
4. Use it in your project:

```python
from service_registry_client import Configuration as SRConfiguration, ApiClient as SRApiClient
from service_registry_client.api.service_api import ServiceApi

from interoperability_registry_client import Configuration as IRConfiguration, ApiClient as IRApiClient
from interoperability_registry_client.api.interoperability_record_api import InteroperabilityRecordApi

base_url = "https://[your-service-catalogue-url]"

# Initialize service-registry client
sr_config = SRConfiguration(host=base_url)
with SRApiClient(configuration=sr_config) as sr_client:
    service_api = ServiceApi(sr_client)
    try:
        service = service_api.get_service("21.T15999", "IedTut", "eosc")
        print(f"Successfully returned Service with id '{service.id}' and name '{service.name}'")
    except Exception as e:
        print(f"Error fetching Service: {e}")

# Initialize interoperability-registry client
ir_config = IRConfiguration(host=base_url)
with IRApiClient(configuration=ir_config) as ir_client:
    interoperability_api = InteroperabilityRecordApi(ir_client)
    try:
        record = interoperability_api.get_interoperability_record("21.T15999", "E0Pkpi", "eosc")
        print(f"Successfully returned Service with id '{record.id}' and name '{record.name}'")
    except Exception as e:
        print(f"Error fetching Interoperability Record: {e}")

```