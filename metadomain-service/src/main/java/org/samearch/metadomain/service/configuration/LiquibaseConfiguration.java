package org.samearch.metadomain.service.configuration;

import liquibase.integration.spring.SpringLiquibase;
import org.samearch.metadomain.api.DbChangelogProvider;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.liquibase.autoconfigure.LiquibaseProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;

@Configuration
@EnableConfigurationProperties(LiquibaseProperties.class)
public class LiquibaseConfiguration {
	@Bean
	@Primary
	public SpringLiquibase liquibase(
		DataSource dataSource,
		List<DbChangelogProvider> changelogProviders
	)
		throws IOException
	{
		var generatedMasterContent = generateMasterYaml(changelogProviders);
		var generatedMasterPath = saveMasterYamlToTempFile(generatedMasterContent);
		var liquibase = new SpringLiquibase();
		liquibase.setDataSource(dataSource);
		liquibase.setChangeLog(generatedMasterPath);
		return liquibase;
	}

	private String generateMasterYaml(List<DbChangelogProvider> providers) {
		var sortedProviders = providers.stream()
			.sorted(Comparator.comparingInt(DbChangelogProvider::order))
			.toList();
		var generatedMasterSb = new StringBuilder();
		generatedMasterSb.append("databaseChangeLog:\n");
		for (var provider : sortedProviders) {
			generatedMasterSb.append("  - include:\n");
			var pathOption = "      file: %s\n".formatted(provider.changelogMasterPath());
			generatedMasterSb.append(pathOption);
		}
		return generatedMasterSb.toString();
	}

	private String saveMasterYamlToTempFile(String masterYamlContent) throws IOException {
		var tempFile = File.createTempFile("liquibase-generated-master-", ".yaml");
		tempFile.deleteOnExit();
		try (var writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(tempFile), StandardCharsets.UTF_8))) {
			writer.println(masterYamlContent);
		}
		return "file:" + tempFile.getAbsolutePath();
	}
}
