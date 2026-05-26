package org.samearch.metadomain.api;

/**
 * Применяется для динамического создания набора чейнджлогов, если они требуются для подключаемых расширений.
 */
public interface DbChangelogProvider {
	String changelogMasterPath();
	default int order() {
		return 100;
	}
}
