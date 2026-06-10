package org.samearch.metadomain.fieldtype.number.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NumberValueRepository extends CrudRepository<NumberValueEntity, Long> {
	Optional<NumberValueEntity> findByFieldIdAndObjectId(Long fieldId, Long objectId);
}
