package it.org.samearch.metadomain.service;

import it.org.samearch.metadomain.service.util.FieldClient;
import it.org.samearch.metadomain.service.util.ObjectClient;
import it.org.samearch.metadomain.service.util.ObjectTypeClient;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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
	protected void createDomainObject_e2e() {
		var fieldClient = new FieldClient(restClient, API_BASE_URL);

		var usedFieldTypeName = "Text field";
		var fieldConfigId = fieldClient.createFiledTypeConfig(usedFieldTypeName, "Simple text field", new HashMap<>());
		var fieldName = "Description";
		var fieldId = fieldClient.createField(fieldName);
		var fieldTypeId = fieldClient.getFieldTypeIdByName(usedFieldTypeName);
		fieldClient.updateField(fieldId, fieldName, fieldTypeId, fieldConfigId);

		var objectTypeClient = new ObjectTypeClient(restClient, API_BASE_URL);
		var domainObjectTypeId = objectTypeClient.createObjectType("Issue", Set.of(fieldId));

		var issueDescription = "Test issue. Do nothing";
		var objectClient = new ObjectClient(restClient, API_BASE_URL);

		var objectId = objectClient.createDomainObject(domainObjectTypeId, Map.of(fieldId, issueDescription));
		assertThat(objectId).isNotNull();

		var objectTypeId = objectClient.getObjectType(objectId);
		assertThat(objectTypeId).isEqualTo(domainObjectTypeId);

		var savedValues = objectClient.getFieldValues(objectId);
		assertThat(savedValues.get(String.valueOf(fieldId))).isEqualTo(issueDescription);
	}
}
