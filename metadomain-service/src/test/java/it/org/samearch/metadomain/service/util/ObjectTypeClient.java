package it.org.samearch.metadomain.service.util;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.Map;
import java.util.Set;

public class ObjectTypeClient extends AbstractTestClient {

	public ObjectTypeClient(RestTestClient restClient, String apiBaseUrl) {
		super(restClient, apiBaseUrl);
	}

	public Long createObjectType(String name, Set<Long> fields) {
		String dotJson = """
                {
                    "name": "%s"
                }
                """.formatted(name);
		Map<?, ?> createdDot = restClient.post()
			.uri(apiBaseUrl + "/objectType")
			.contentType(MediaType.APPLICATION_JSON)
			.body(dotJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		Long domainObjectTypeId = ((Number) createdDot.get("id")).longValue();

		String addFieldJson = """
                {
                	"name": "%s",
                    "fieldIds": %s
                }
                """.formatted(name, fields.toString());
		restClient.put()
			.uri(apiBaseUrl + "/objectType/%d".formatted(domainObjectTypeId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(addFieldJson)
			.exchange()
			.expectStatus().isOk();
		return domainObjectTypeId;
	}
}
