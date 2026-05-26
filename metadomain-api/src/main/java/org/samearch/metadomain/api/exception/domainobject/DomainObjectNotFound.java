package org.samearch.metadomain.api.exception.domainobject;

public class DomainObjectNotFound extends DomainObjectException {
	public DomainObjectNotFound(Long domainObjectId) {
		super("Object #" + domainObjectId + " not found");
	}
}
