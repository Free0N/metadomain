package org.samearch.metadomain.lib.domainobject;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.DomainObjectManager;
import org.samearch.metadomain.api.DomainObjectTypeManager;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.FieldManager;
import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.field.FieldNotConfigured;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;
import org.samearch.metadomain.lib.domainobject.dao.DomainObjectEntity;
import org.samearch.metadomain.lib.domainobject.dao.DomainObjectRepository;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DefaultDomainObjectManager implements DomainObjectManager {

	private final DomainObjectRepository objectRepository;
	private final DomainObjectTypeManager objectTypeManager;
	private final FieldManager fieldManager;

	@Override
	@Transactional
	public DomainObject createObject(Long objectTypeId, Map<Long, Object> fieldValues)
		throws ObjectTypeNotFound, FieldNotFound, FieldNotConfigured, IncompatibleValueType
	{
		objectTypeManager.getObjectTypeById(objectTypeId)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeId));
		var entity = new DomainObjectEntity();
		entity.setTypeId(objectTypeId);
		var savedEntity = objectRepository.save(entity);
		var object = entityToObject(savedEntity);
		fillFieldValues(object, fieldValues);
		return object;
	}

	@Override
	@Transactional
	public Optional<DomainObject> getObjectById(Long objectId)
		throws ObjectTypeNotFound, FieldNotConfigured, IncompatibleValueType, FieldNotFound
	{
		var entity = objectRepository.findById(objectId)
				.orElse(null);
		if (entity == null) {
			return Optional.empty();
		}
		var object = entityToObject(entity);
		var fieldValues = getFieldValuesForObject(object);
		fillFieldValues(object, fieldValues);
		return Optional.of(object);
	}

	@Override
	@Transactional
	public DomainObject updateObjectType(Long objectId, Long objectTypeId, Map<Long, Object> fieldValues)
		throws DomainObjectNotFound, ObjectTypeNotFound, IncompatibleValueType, FieldTypeConfigNotFound
	{
		var entity = objectRepository.findById(objectId)
			.orElseThrow(() -> new DomainObjectNotFound(objectId));
		var object = entityToObject(entity);
		var newObjectType = objectTypeManager.getObjectTypeById(objectTypeId)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeId));
		if (!newObjectType.equals(object.type())) {
			object.type(newObjectType);
			entity.setTypeId(objectTypeId);
			entity = objectRepository.save(entity);
		}
		setFieldValues(object, fieldValues);
		return entityToObject(entity);
	}

	@Override
	@Transactional
	public DomainObject deleteObject(Long objectId) throws DomainObjectNotFound, ObjectTypeNotFound {
		var objectEntity = objectRepository.findById(objectId)
				.orElseThrow(() -> new DomainObjectNotFound(objectId));
		var object = entityToObject(objectEntity);
		// TODO: добавить код для удаления значений полей, связанных с удаляемым доменным объектом
		objectRepository.delete(objectEntity);
		return object;
	}

	private void fillFieldValues(DomainObject object, Map<Long, Object> fieldValues)
		throws FieldNotFound, FieldNotConfigured, IncompatibleValueType
	{
		for (var entry : fieldValues.entrySet()) {
			var id = entry.getKey();
			var value = entry.getValue();
			var field = fieldManager.getFieldById(id)
				.orElseThrow(() -> new FieldNotFound(id));
			var fieldConfig = field.type().configManager().getFieldTypeConfigForField(id)
				.orElseThrow(() -> {
					var errorMessage = "Can't find configuration for field '%s' with type '%s'"
						.formatted(field.name(), field.type().name());
					return new FieldNotConfigured(errorMessage);
				});
			field.type().setValue(object, field, fieldConfig, value);
		}
	}

	private DomainObject entityToObject(DomainObjectEntity entity) throws ObjectTypeNotFound {
		var object = new SimpleDomainObject();
		object.id(entity.getId());
		var objectType = objectTypeManager.getObjectTypeById(entity.getTypeId())
			.orElseThrow(() -> new ObjectTypeNotFound(entity.getTypeId()));
		object.type(objectType);
		return object;
	}

	private Map<Long, Object> getFieldValuesForObject(DomainObject object) {
		var fieldValues = new HashMap<Long, Object>();
		object.type().fields().forEach(field -> {
			var value = field.type().getValue(object, field);
			fieldValues.put(field.id(), value);
		});
		return fieldValues;
	}

	private void setFieldValues(DomainObject object, Map<Long, Object> fieldValues)
		throws FieldTypeConfigNotFound, IncompatibleValueType
	{
		for (Field typeField : object.type().fields()) {
			var fieldId = typeField.id();
			if (fieldValues.containsKey(fieldId)) {
				var newFieldValue = fieldValues.get(fieldId);
				var fieldTypeConfig = typeField.type().configManager().getFieldTypeConfigForField(fieldId)
					.orElseThrow(() -> {
						var errorMessage = "Can't set value for field #%s: can't find field type config"
							.formatted(fieldId);
						return new FieldTypeConfigNotFound(errorMessage);
					});
				typeField.type().setValue(object, typeField, fieldTypeConfig, newFieldValue);
			}
		}
	}

}
