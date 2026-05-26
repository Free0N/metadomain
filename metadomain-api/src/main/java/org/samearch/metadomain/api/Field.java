package org.samearch.metadomain.api;

import org.samearch.metadomain.api.fieldtype.FieldType;

/**
 * Представление поля доменного объекта.
 */
public interface Field extends IdentitifedObject {
	String name();
	FieldType type();
}
