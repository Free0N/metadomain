package org.samearch.metadomain.api;

import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNameAlreadyInUse;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Описывает операции, применимые к доменным объектам.
 */
public interface DomainObjectTypeManager {
	DomainObjectType createObjectType(String name) throws ObjectTypeNameAlreadyInUse;
	Optional<DomainObjectType> getObjectTypeById(Long objectTypeId);
	Optional<DomainObjectType> getObjectTypeByName(String objectTypeName);
	DomainObjectType updateObjectType(Long objectTypeId, String name, List<Long> fieldIds)
		throws DomainObjectNotFound, FieldNotFound, ObjectTypeNameAlreadyInUse, ObjectTypeNotFound;
	DomainObjectType deleteObjectType(Long objectTypeId) throws ObjectTypeNotFound;
	Set<DomainObjectType> getAll();
}
