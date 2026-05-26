package org.samearch.metadomain.fieldtype.text.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TextFieldValueRepository extends CrudRepository<TextFieldValueEntity, Long> {
}
