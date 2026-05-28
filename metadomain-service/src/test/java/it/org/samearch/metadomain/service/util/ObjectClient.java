package it.org.samearch.metadomain.service.util;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

public class ObjectClient extends AbstractTestClient {

	private final ObjectMapper objectMapper = new ObjectMapper();

	public ObjectClient(RestTestClient restClient, String apiBaseUrl) {
		super(restClient, apiBaseUrl);
	}

	public Long createDomainObject(Long typeId, Map<Long, Object> fieldValues) {
		var fieldValuesJson = objectMapper.writeValueAsString(fieldValues);
		String domainObjectJson = """
                {
                    "typeId": %d,
                    "fieldValues": %s
                }
                """.formatted(typeId, fieldValuesJson);

		Map<?, ?> createdDomainObject = restClient.post()
			.uri(apiBaseUrl + "/object")
			.contentType(MediaType.APPLICATION_JSON)
			.body(domainObjectJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		var objectId = (Integer) createdDomainObject.get("id");
		return objectId.longValue();
	}

	public Long getObjectType(Long objectId) {
		var domainObject = restClient.get()
			.uri(apiBaseUrl + "/object/" + objectId)
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		var typeId = (Integer) domainObject.get("typeId");
		return typeId.longValue();
	}

	public Map<String, Object> getFieldValues(Long objectId) {
		var domainObject = restClient.get()
			.uri(apiBaseUrl + "/object/" + objectId)
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		return (Map<String, Object>) domainObject.get("fieldValues");
	}
}
