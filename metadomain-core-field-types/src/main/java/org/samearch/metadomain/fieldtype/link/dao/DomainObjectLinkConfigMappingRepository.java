package org.samearch.metadomain.fieldtype.link.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DomainObjectLinkConfigMappingRepository extends CrudRepository<DomainObjectLinkMappingEntity, Long> {
	Optional<DomainObjectLinkMappingEntity> findByFieldId(Long fieldId);
}
