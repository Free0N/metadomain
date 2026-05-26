package org.samearch.metadomain.api.fieldtype;

import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.IdentitifedObject;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;

/**
 * Представление типа поля доменного объекта.
 */
public interface FieldType extends IdentitifedObject {
	String name();
	void setValue(DomainObject domainObject, Field field, FieldTypeConfig typeConfig, Object value) throws IncompatibleValueType;
	Object getValue(DomainObject domainObject, Field field);
	FieldTypeConfigManager configManager();
}
