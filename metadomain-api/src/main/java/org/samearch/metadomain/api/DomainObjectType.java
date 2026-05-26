package org.samearch.metadomain.api;

import java.util.List;

/**
 * Представление типа доменного объекта.
 */
public interface DomainObjectType extends IdentitifedObject {
	String name();
	List<Field> fields();
	void fields(List<Field> fields);
}
