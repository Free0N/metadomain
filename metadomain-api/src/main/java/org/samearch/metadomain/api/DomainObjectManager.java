package org.samearch.metadomain.api;

import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.field.FieldNotConfigured;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;

import java.util.Map;
import java.util.Optional;

public interface DomainObjectManager {
	DomainObject createObject(Long objectTypeId, Map<Long, Object> fieldValues)
		throws ObjectTypeNotFound, FieldNotFound, FieldNotConfigured, IncompatibleValueType;
	Optional<DomainObject> getObjectById(Long objectId)
		throws ObjectTypeNotFound, FieldNotConfigured, IncompatibleValueType, FieldNotFound;
	DomainObject updateObjectType(Long objectId, Long objectTypeId, Map<Long, Object> fieldValues)
		throws DomainObjectNotFound, ObjectTypeNotFound, IncompatibleValueType, FieldTypeConfigNotFound;
	DomainObject deleteObject(Long objectId) throws DomainObjectNotFound, ObjectTypeNotFound;
}
