package org.samearch.metadomain.lib.fieldtype;

import org.samearch.metadomain.api.fieldtype.FieldType;
import org.samearch.metadomain.api.FieldTypeManager;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Component
public class DefaultFieldTypeManager implements FieldTypeManager {

	private final HashMap<String, FieldType> typesByClassName = new HashMap<>();
	private final HashMap<Long, FieldType> typesById = new HashMap<>();

	@Autowired
	public DefaultFieldTypeManager(List<FieldType> fieldTypes) {
		fieldTypes.forEach(this::registerFieldType);
	}

	private void registerFieldType(FieldType fieldType) {
		var actualFieldClassName = AopUtils.getTargetClass(fieldType).getCanonicalName();
		var fieldTypeId = (long) typesByClassName.size();
		fieldType.id(fieldTypeId);
		typesByClassName.put(actualFieldClassName, fieldType);
		typesById.put(fieldTypeId, fieldType);
	}

	@Override
	public List<FieldType> getAllFieldTypes() {
		return new ArrayList<>(typesByClassName.values());
	}

	@Override
	public Optional<FieldType> getFieldTypeByClassName(String fieldTypeClassName) {
		return Optional.ofNullable(typesByClassName.get(fieldTypeClassName));
	}

	@Override
	public Optional<FieldType> getFieldTypeById(Long fieldTypeId) {
		return Optional.ofNullable(typesById.get(fieldTypeId));
	}
}
