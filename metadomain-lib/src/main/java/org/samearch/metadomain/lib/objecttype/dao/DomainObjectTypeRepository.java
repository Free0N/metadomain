package org.samearch.metadomain.lib.objecttype.dao;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface DomainObjectTypeRepository extends CrudRepository<DomainObjectTypeEntity, Long> {
	Optional<DomainObjectTypeEntity> findByTypeName(String typeName);
}
