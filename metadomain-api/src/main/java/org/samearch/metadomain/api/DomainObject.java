package org.samearch.metadomain.api;

import java.util.Map;

/**
 * Представление абстрактного объекта приложения.
 */
public interface DomainObject extends IdentitifedObject {
	DomainObjectType type();
	void type(DomainObjectType type);
	Map<Long, Object> fieldValues();
	void fieldValues(Map<Long, Object> fieldValues);
}
