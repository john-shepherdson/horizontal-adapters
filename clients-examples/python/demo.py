import logging
from interoperability_registry_python_client import Configuration as IRConfiguration, ApiClient as IRApiClient
from interoperability_registry_python_client.api.interoperability_record_api import InteroperabilityRecordApi

from service_registry_python_client import Configuration as SRConfiguration, ApiClient as SRApiClient
from service_registry_python_client.api.service_api import ServiceApi

# Setup logging
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger("DemoApplication")

def main():
    base_url = "https://dev.providers.sandbox.eosc-beyond.eu/api"

    # Initialize service-registry client
    sr_config = SRConfiguration(host=base_url)
    with SRApiClient(configuration=sr_config) as sr_client:
        service_api = ServiceApi(sr_client)
        try:
            service = service_api.get_service("21.T15999", "IedTut", "eosc")
            logger.info("Successfully returned Service with id '%s' and name '%s'",
                        service.id, service.name)
        except Exception as e:
            logger.error("Error fetching Service: %s", e)

    # Initialize interoperability-registry client
    ir_config = IRConfiguration(host=base_url)
    with IRApiClient(configuration=ir_config) as ir_client:
        interoperability_api = InteroperabilityRecordApi(ir_client)
        try:
            record = interoperability_api.get_interoperability_record("21.T15999", "E0Pkpi", "eosc")
            logger.info("Successfully returned Interoperability Record with id '%s' and title '%s'",
                        record.id, record.title)
        except Exception as e:
            logger.error("Error fetching Interoperability Record: %s", e)

if __name__ == "__main__":
    main()
