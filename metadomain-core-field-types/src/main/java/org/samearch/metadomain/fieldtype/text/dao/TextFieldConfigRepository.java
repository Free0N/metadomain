package org.samearch.metadomain.fieldtype.text.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TextFieldConfigRepository extends CrudRepository<TextFieldConfigEntity, Long> {
	Optional<TextFieldConfigEntity> findByConfigurationName(String configName);
}
