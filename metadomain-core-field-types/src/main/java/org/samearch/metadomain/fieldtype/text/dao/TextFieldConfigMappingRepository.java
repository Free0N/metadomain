package org.samearch.metadomain.fieldtype.text.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TextFieldConfigMappingRepository extends CrudRepository<TextFieldConfigMappingEntity, Long> {
	Optional<TextFieldConfigMappingEntity> findByFieldId(Long fieldId);
}
