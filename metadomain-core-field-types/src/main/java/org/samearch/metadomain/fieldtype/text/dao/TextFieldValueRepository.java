package org.samearch.metadomain.fieldtype.text.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TextFieldValueRepository extends CrudRepository<TextFieldValueEntity, Long> {
	Optional<TextFieldValueEntity> findByFieldIdAndObjectId(Long fieldId, Long objectId);
}
