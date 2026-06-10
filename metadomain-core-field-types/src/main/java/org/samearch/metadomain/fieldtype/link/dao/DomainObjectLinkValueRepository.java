package org.samearch.metadomain.fieldtype.link.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DomainObjectLinkValueRepository extends CrudRepository<DomainObjectLinkValueEntity, Long> {
	Optional<DomainObjectLinkValueEntity> findByFieldIdAndObjectId(Long fieldId, Long objectId);
}
