package org.samearch.metadomain.fieldtype.text;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.AbstractIdentifiedFieldType;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldValueEntity;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldValueRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TextFieldType extends AbstractIdentifiedFieldType {
	private final TextFieldConfigManager configManager;
	private final TextFieldValueRepository valueRepository;

	@Override
	public String name() {
		return "Text field";
	}

	@Override
	public void setValue(DomainObject domainObject, Field field, FieldTypeConfig typeConfig, Object value)
		throws IncompatibleValueType
	{
		// TODO: при сохранении значения текстового поля добавить проверку на соответствие конфигурации
		var entity = valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.orElseGet(() -> {
				var newValueEntity = new TextFieldValueEntity();
				newValueEntity.setFieldId(field.id());
				newValueEntity.setObjectId(domainObject.id());
				return newValueEntity;
			});
		entity.setValue(objectToString(value));
		valueRepository.save(entity);
	}

	@Override
	public Object getValue(DomainObject domainObject, Field field) {
		return valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.map(TextFieldValueEntity::getValue)
			.orElse(null);
	}

	@Override
	public FieldTypeConfigManager configManager() {
		return configManager;
	}

	private String objectToString(Object o) {
		if (o == null) {
			return null;
		} else if (o instanceof String str) {
			return str;
		} else {
			return o.toString();
		}
	}
}
