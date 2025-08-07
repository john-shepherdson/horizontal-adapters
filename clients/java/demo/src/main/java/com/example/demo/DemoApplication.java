package com.example.demo;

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
