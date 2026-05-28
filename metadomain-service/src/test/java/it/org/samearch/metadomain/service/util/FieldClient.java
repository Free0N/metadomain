package it.org.samearch.metadomain.service.util;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class FieldClient {

	private final RestTestClient restClient;
	private final String apiBaseUrl;

	private final ObjectMapper objectMapper = new ObjectMapper();

	public FieldClient(RestTestClient restClient, String apiBaseUrl) {
		this.restClient = restClient;
		this.apiBaseUrl = apiBaseUrl;
	}

	public Long getFieldTypeIdByName(String fieldTypeName) {
		var fieldTypesResponse = restClient.get()
			.uri(apiBaseUrl + "/fieldTypes")
			.exchange()
			.expectStatus().isOk()
			.expectBody(List.class)
			.returnResult()
			.getResponseBody();
		assertThat(fieldTypesResponse).isNotEmpty();
		Map<?, ?> selectedFieldType = ((List<Map<?, ?>>) fieldTypesResponse).stream()
			.filter(type -> fieldTypeName.equals(type.get("name")))
			.findFirst()
			.orElseThrow(() -> new AssertionError("FieldType '%s' not found".formatted(fieldTypeName)));
		return ((Number) selectedFieldType.get("id")).longValue();
	}

	/**
	 * Создает конфигурацию для указанного типа поля
	 *
	 * @param fieldTypeName имя типа поля, для которого нужно создать конфигурацию. Тип поля должен существовать в системе
	 * @param fieldTypeConfigName имя создаваемой конфигурации
	 * @param config параметры конфигурации
	 * @return идентификатор созданной конфигурации
	 */
	public Long createFiledTypeConfig(String fieldTypeName, String fieldTypeConfigName, Map<String, Object> config) {
		var fieldTypeId = getFieldTypeIdByName(fieldTypeName);
		var configArguments = objectMapper.writeValueAsString(config);
		String configJson = """
                {
                	"name": "%s",
                	"config": %s
                }
                """.formatted(fieldTypeConfigName, configArguments);
		Map<?, ?> createdConfig = restClient.post()
			.uri(apiBaseUrl + "/fieldType/%d/config".formatted(fieldTypeId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(configJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		return ((Number) createdConfig.get("id")).longValue();
	}

	public Long createField(String fieldName) {
		var fieldJson = """
                {
                    "name": "%s"
                }
                """.formatted(fieldName);
		var createdField = restClient.post()
			.uri(apiBaseUrl + "/field")
			.contentType(MediaType.APPLICATION_JSON)
			.body(fieldJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();
		return ((Number) createdField.get("id")).longValue();
	}

	/**
	 * Обновляет настройки существующего поля
	 *
	 * @param fieldId идентификатор обновляемого поля
	 * @param fieldName новое имя поля
	 * @param typeId новый тип поля
	 * @param configId конфигурация типа для поля
	 */
	public void updateField(Long fieldId, String fieldName, Long typeId, Long configId) {
		var setFieldTypeAndConfigJson = """
				{
					"name": "%s",
					"typeId": %d,
					"fieldTypeConfigurationId": %d
				}
				""".formatted(fieldName, typeId, configId);
		restClient.put()
			.uri(apiBaseUrl + "/field/%d".formatted(fieldId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(setFieldTypeAndConfigJson)
			.exchange()
			.expectStatus().isOk();
	}
}
