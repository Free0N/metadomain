package org.samearch.metadomain.fieldtype.number;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.AbstractIdentifiedFieldType;
import org.samearch.metadomain.fieldtype.number.dao.NumberValueEntity;
import org.samearch.metadomain.fieldtype.number.dao.NumberValueRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NumberFieldType extends AbstractIdentifiedFieldType {
	private final NumberFieldConfigManager configManager;
	private final NumberValueRepository valueRepository;

	@Override
	public String name() {
		return "Number field";
	}

	@Override
	public void setValue(DomainObject domainObject, Field field, FieldTypeConfig typeConfig, Object value)
		throws IncompatibleValueType
	{
		var valueEntity = valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.orElseGet(() -> {
				var entity = new NumberValueEntity();
				entity.setFieldId(field.id());
				entity.setObjectId(domainObject.id());
				return entity;
			});
		if (value instanceof Number numberValue) {
			valueEntity.setValue(numberValue.longValue());
			valueRepository.save(valueEntity);
		} else {
			var errorMessage = "Unable to set value for field #%s for object #%s: value has type '%s' but Number expected"
				.formatted(field.id(), domainObject.id(), value.getClass().getCanonicalName());
			throw new IncompatibleValueType(errorMessage);
		}
	}

	@Override
	public Object getValue(DomainObject domainObject, Field field) {
		return valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.map(NumberValueEntity::getValue)
			.orElse(null);
	}

	@Override
	public FieldTypeConfigManager configManager() {
		return configManager;
	}
}
