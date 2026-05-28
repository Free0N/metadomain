package it.org.samearch.metadomain.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

public class FieldTypeControllerTest extends AbstractMetadomainIntegrationTest {
	@Test
	protected void fetchFieldTypes() {
		restClient.get()
			.uri("/rest/api/1/fieldTypes")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$").isArray();
	}
}
