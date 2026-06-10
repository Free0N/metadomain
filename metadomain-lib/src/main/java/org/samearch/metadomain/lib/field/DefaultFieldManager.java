package org.samearch.metadomain.lib.field;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.FieldManager;
import org.samearch.metadomain.api.FieldTypeManager;
import org.samearch.metadomain.api.exception.field.FieldNameAlreadyInUse;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.field.FieldTypeConfigurationAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeNotFound;
import org.samearch.metadomain.lib.field.dao.FieldEntity;
import org.samearch.metadomain.lib.field.dao.FieldRepository;
import org.springframework.aop.support.AopUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
@Slf4j
public class DefaultFieldManager implements FieldManager {

	private final FieldRepository fieldRepository;
	private final FieldTypeManager fieldTypeManager;

	@Override
	public Optional<Field> getFieldById(Long fieldId) {
		return fieldRepository.findById(fieldId)
			.map(this::entityToObject);
	}

	@Override
	public Field createField(String name) throws FieldNameAlreadyInUse {
		expectNameIsFree(name);
		var fieldEntity = new FieldEntity();
		fieldEntity.setName(name);
		fieldRepository.save(fieldEntity);
		return entityToObject(fieldEntity);
	}

	@Override
	@Transactional
	public Field updateField(Long fieldId, String name, Long fieldTypeId, Long fieldTypeConfigId)
		throws FieldNotFound, FieldNameAlreadyInUse, FieldTypeConfigNotFound, FieldTypeConfigurationAlreadyInUse, FieldTypeNotFound
	{
		var fieldEntity = expectFieldExists(fieldId);
		expectNameIsFreeWhenRename(fieldEntity, name);
		fieldEntity.setName(name);
		var fieldType = fieldTypeManager.getFieldTypeById(fieldTypeId)
			.orElseThrow(() -> new FieldTypeNotFound(fieldTypeId));
		var fieldTypeConfig = fieldType.configManager()
			.getFieldTypeConfigById(fieldTypeConfigId)
			.orElseThrow(() -> new FieldTypeConfigNotFound(fieldTypeConfigId));
		fieldType.configManager().setFieldTypeConfigForField(fieldId, fieldTypeConfig);
		var actualFieldTypeClassName = AopUtils.getTargetClass(fieldType).getCanonicalName();
		fieldEntity.setTypeClassName(actualFieldTypeClassName);
		fieldRepository.save(fieldEntity);
		return entityToObject(fieldEntity);
	}

	@Override
	public Field delete(Long fieldId) throws FieldNotFound {
		var fieldEntity = fieldRepository.findById(fieldId)
			.orElseThrow(() -> new FieldNotFound(fieldId));
		var field = entityToObject(fieldEntity);
		fieldRepository.delete(fieldEntity);
		return field;
	}

	@Override
	public List<Field> getAll() {
		return StreamSupport.stream(fieldRepository.findAll().spliterator(), false)
			.map(this::entityToObject)
			.collect(Collectors.toList());
	}

	@Override
	public Optional<Field> getFieldByName(String fieldName) {
		return fieldRepository.findByName(fieldName)
			.map(this::entityToObject);
	}

	private Field entityToObject(FieldEntity entity) {
		var fieldTypeClassName = entity.getTypeClassName();
		var fieldType = fieldTypeManager.getFieldTypeByClassName(fieldTypeClassName)
			.orElse(null);
		return new SimpleField(
			entity.getId(),
			entity.getName(),
			fieldType
		);
	}

	private FieldEntity expectFieldExists(Long fieldId) throws FieldNotFound {
		return fieldRepository.findById(fieldId)
			.orElseThrow(() -> new FieldNotFound(fieldId));
	}

	private void expectNameIsFree(String name) throws FieldNameAlreadyInUse {
		var fieldEntityHolder = fieldRepository.findByName(name);
		if (fieldEntityHolder.isPresent()) {
			throw new FieldNameAlreadyInUse(name);
		}
	}

	private void expectNameIsFreeWhenRename(FieldEntity fieldEntity, String newName) throws FieldNameAlreadyInUse {
		var currentName = fieldEntity.getName();
		if (!currentName.equals(newName)) {
			expectNameIsFree(newName);
		}
	}

}
