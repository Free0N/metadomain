package org.samearch.metadomain.lib.objecttype;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.samearch.metadomain.api.DomainObjectType;
import org.samearch.metadomain.api.DomainObjectTypeManager;
import org.samearch.metadomain.api.FieldManager;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNameAlreadyInUse;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;
import org.samearch.metadomain.lib.field.dao.FieldEntity;
import org.samearch.metadomain.lib.field.dao.FieldRepository;
import org.samearch.metadomain.lib.objecttype.dao.DomainObjectTypeEntity;
import org.samearch.metadomain.lib.objecttype.dao.DomainObjectTypeRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
@Slf4j
public class DefaultDomainObjectTypeManager implements DomainObjectTypeManager {

	private final DomainObjectTypeRepository typeRepository;
	private final FieldManager fieldManager;
	private final FieldRepository fieldRepository;

	@Override
	public DomainObjectType createObjectType(String name) throws ObjectTypeNameAlreadyInUse {
		expectTypeNameIsFree(name);
		var objectTypeEntity = new DomainObjectTypeEntity();
		objectTypeEntity.setTypeName(name);
		var savedTypeEntity = typeRepository.save(objectTypeEntity);
		return entityToObject(savedTypeEntity);
	}

	@Override
	public Optional<DomainObjectType> getObjectTypeById(Long objectTypeId) {
		return typeRepository.findById(objectTypeId)
				.map(this::entityToObject);
	}

	@Override
	public DomainObjectType updateObjectType(Long objectTypeId, String name, List<Long> fieldIds)
		throws ObjectTypeNotFound, ObjectTypeNameAlreadyInUse
	{
		var typeEntity = typeRepository.findById(objectTypeId)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeId));
		var currentTypeName = typeEntity.getTypeName();
		if (!currentTypeName.equals(name)) {
			expectTypeNameIsFree(name);
			typeEntity.setTypeName(name);
		}
		typeEntity.getFields().clear();
		if (fieldIds != null && !fieldIds.isEmpty()) {
			var newFieldLinkEntities = fieldIds.stream()
				.map(fieldRepository::findById)
				.flatMap(Optional::stream)
				.toList();
			typeEntity.setFields(newFieldLinkEntities);
		}
		var savedTypeEntity = typeRepository.save(typeEntity);
		return this.entityToObject(savedTypeEntity);
	}

	@Override
	public DomainObjectType deleteObjectType(Long objectTypeId) throws ObjectTypeNotFound {
		var savedEntity = typeRepository.findById(objectTypeId)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeId));
		var domainObject = this.entityToObject(savedEntity);
		typeRepository.delete(savedEntity);
		return domainObject;
	}

	@Override
	public Set<DomainObjectType> getAll() {
		return StreamSupport.stream(typeRepository.findAll().spliterator(), false)
			.map(this::entityToObject)
			.collect(Collectors.toSet());
	}

	private DomainObjectType entityToObject(DomainObjectTypeEntity entity) {
		var objectType = new SimpleDomainObjectType(entity.getTypeName());
		objectType.id(entity.getId());
		var typeFields = entity.getFields().stream()
			.map(FieldEntity::getId)
			.map(fieldManager::getFieldById)
			.flatMap(Optional::stream)
			.toList();
		objectType.fields(typeFields);
		return objectType;
	}

	private void expectTypeNameIsFree(String typeName) throws ObjectTypeNameAlreadyInUse {
		var alreadySavedTypeWithSameName = typeRepository.findByTypeName(typeName);
		if (alreadySavedTypeWithSameName.isPresent()) {
			throw new ObjectTypeNameAlreadyInUse(typeName);
		}
	}

}
