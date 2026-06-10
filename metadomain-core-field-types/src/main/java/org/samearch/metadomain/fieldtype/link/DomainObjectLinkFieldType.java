package org.samearch.metadomain.fieldtype.link;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.DomainObjectManager;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.AbstractIdentifiedFieldType;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkValueEntity;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkValueRepository;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DomainObjectLinkFieldType extends AbstractIdentifiedFieldType {
	private final ObjectLinksConfigManager objectLinksConfigManager;
	private final DomainObjectLinkValueRepository valueRepository;
	private final ApplicationContext appContext;

	@Override
	public String name() {
		return "Linked object field";
	}

	@Override
	public void setValue(DomainObject domainObject, Field field, FieldTypeConfig typeConfig, Object value)
		throws IncompatibleValueType
	{
		if (!DomainObject.class.isAssignableFrom(value.getClass())) {
			var errorMessage = "Unable to create link for object #%s: expected DomainObject as linked object, but get '%s'"
				.formatted(domainObject.id(), value.getClass().getCanonicalName());
			throw new IncompatibleValueType(errorMessage);
		}
		var valueEntity = valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.orElseGet(() -> {
				var entity = new DomainObjectLinkValueEntity();
				entity.setFieldId(field.id());
				entity.setObjectId(domainObject.id());
				return entity;
			});
		var linkedObject = (DomainObject) value;
		var linkedObjectId = linkedObject.id();
		try {
			domainObjectManager().getObjectById(linkedObjectId)
				.orElseThrow(() -> new DomainObjectNotFound(linkedObjectId));
			valueEntity.setValue(linkedObjectId);
			valueRepository.save(valueEntity);
		} catch (Exception e) {
			log.error(
				"can't create link between objects #{} -> #{}: {}",
				domainObject.id(),
				linkedObjectId,
				e.getMessage()
			);
		}
	}

	@Override
	public Object getValue(DomainObject domainObject, Field field) {
		return valueRepository.findByFieldIdAndObjectId(field.id(), domainObject.id())
			.map(DomainObjectLinkValueEntity::getValue)
			.map(linkedObjectId -> {
				try {
					return domainObjectManager().getObjectById(linkedObjectId)
						.orElse(null);
				} catch (Exception e) {
					log.error("Can't find linked object #{}: {}", linkedObjectId, e.getMessage());
					return null;
				}
			});
	}

	@Override
	public FieldTypeConfigManager configManager() {
		return objectLinksConfigManager;
	}

	private DomainObjectManager domainObjectManager() {
		return appContext.getBean(DomainObjectManager.class);
	}
}
