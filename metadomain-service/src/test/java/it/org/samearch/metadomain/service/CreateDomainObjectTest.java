package it.org.samearch.metadomain.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Тест описывает простой флоу создания доменного объекта.
 * Без обработки ошибок и т.п.
 *
 * Общий флоу такой:
 * 1. Проверяем наличие текстового типа полей в системе. Если текстовые поля не поддерживаются - падаем
 * 2. Создаем текстовое поле с именем Description
 * 3. Создаем новый тип доменных объектов - Issue
 * 4. Указываем, что поле Description релевантно для типа объектов Issue
 * 5. Создаем доменный объект типа Issue передав значение для поля Description
 * 6. Проверяем, что объект создался, а значение поля Description для него установлено корректно
 */
public class CreateDomainObjectTest extends AbstractMetadomainIntegrationTest {

	@Test
	protected void createDomainObject_smoke() {
		// --- 1. Получить список FieldType и 2. Выбрать нужный по имени (например, "String") ---
		// Предполагаем, что базовые типы (String, Integer) уже зашиты в БД через Liquibase
		var fieldTypesResponse = restClient.get()
			.uri(API_BASE_URL + "/fieldTypes")
			.exchange()
			.expectStatus().isOk()
			.expectBody(List.class)
			.returnResult()
			.getResponseBody();

		assertThat(fieldTypesResponse).isNotEmpty();

		// Ищем FieldType с именем "String" в полученном списке карт
		Map<?, ?> selectedFieldType = ((List<Map<?, ?>>) fieldTypesResponse).stream()
			.filter(type -> "Text field".equals(type.get("name")))
			.findFirst()
			.orElseThrow(() -> new AssertionError("FieldType 'Text field' not found"));

		Long fieldTypeId = ((Number) selectedFieldType.get("id")).longValue();


		// --- 3. Создать новую конфигурацию FieldConfiguration для выбранного FieldType ---
		String configJson = """
                {
                	"name": "Simple text field",
                	"config": {}
                }
                """;

		Map<?, ?> createdConfig = restClient.post()
			.uri(API_BASE_URL + "/fieldType/%d/config".formatted(fieldTypeId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(configJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();

		Long fieldConfigId = ((Number) createdConfig.get("id")).longValue();


		// --- 4. Создать новое поле (Field) ---
		var fieldName = "Description";
		String fieldJson = """
                {
                    "name": "%s"
                }
                """.formatted(fieldName);

		Map<?, ?> createdField = restClient.post()
			.uri(API_BASE_URL + "/field")
			.contentType(MediaType.APPLICATION_JSON)
			.body(fieldJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();

		Long fieldId = ((Number) createdField.get("id")).longValue();

		var setFieldTypeAndConfigJson = """
				{
					"name": "%s",
					"typeId": %d,
					"fieldTypeConfigurationId": %d
				}
				""".formatted(fieldName, fieldTypeId, fieldConfigId);
		restClient.put()
			.uri(API_BASE_URL + "/field/%d".formatted(fieldId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(setFieldTypeAndConfigJson)
			.exchange()
			.expectStatus().isOk();


		// --- 5. Создать новый тип доменных сущностей (DomainObjectType) ---
		var objectTypeName = "Issue";
		String dotJson = """
                {
                    "name": "%s"
                }
                """.formatted(objectTypeName);

		Map<?, ?> createdDot = restClient.post()
			.uri(API_BASE_URL + "/objectType")
			.contentType(MediaType.APPLICATION_JSON)
			.body(dotJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();

		Long domainObjectTypeId = ((Number) createdDot.get("id")).longValue();


		// --- 6. Сконфигурировать его, добавив созданное поле (Field) ---
		// Предполагаем PATCH или PUT эндпоинт для обновления связей (например, /api/domain-object-types/{id}/fields)
		String addFieldJson = """
                {
                	"name": "%s",
                    "fieldIds": [%d]
                }
                """.formatted(objectTypeName, fieldId);

		restClient.put()
			.uri(API_BASE_URL + "/objectType/%d".formatted(domainObjectTypeId))
			.contentType(MediaType.APPLICATION_JSON)
			.body(addFieldJson)
			.exchange()
			.expectStatus().isOk();

		// --- 7. Создать новый доменный объект (DomainObject) ---
		// Передаем тип объекта и динамическое значение для созданного поля
		String domainObjectJson = """
                {
                    "typeId": %d,
                    "fieldValues": {
                        "%d": "My First Integration Test Article"
                    }
                }
                """.formatted(domainObjectTypeId, fieldId);

		Map<?, ?> createdDomainObject = restClient.post()
			.uri(API_BASE_URL + "/object")
			.contentType(MediaType.APPLICATION_JSON)
			.body(domainObjectJson)
			.exchange()
			.expectStatus().isCreated()
			.expectBody(Map.class)
			.returnResult()
			.getResponseBody();

		// Финальные проверки структуры созданного объекта
		assertThat(createdDomainObject.get("id")).isNotNull();
		assertThat(((Number) createdDomainObject.get("typeId")).longValue()).isEqualTo(domainObjectTypeId);

		// Проверяем, что значение поля корректно сохранилось и вернулось
		Map<?, ?> savedValues = (Map<?, ?>) createdDomainObject.get("fieldValues");
		assertThat(savedValues.get(String.valueOf(fieldId))).isEqualTo("My First Integration Test Article");
	}
}
