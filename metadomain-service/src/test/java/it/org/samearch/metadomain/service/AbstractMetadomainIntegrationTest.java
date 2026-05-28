package it.org.samearch.metadomain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(
	webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
	classes = org.samearch.metadomain.service.MetadomainRestApiService.class
)
@AutoConfigureRestTestClient
@Testcontainers
public class AbstractMetadomainIntegrationTest {

	protected static final String API_BASE_URL = "/rest/api/1";

	@Container
	@ServiceConnection
	protected static final PostgreSQLContainer<?> postgresContainer = new PostgreSQLContainer<>("postgres:16-alpine");
	@LocalServerPort
	protected int port;
	@Autowired
	protected RestTestClient restClient;

	static {
		postgresContainer.start();
	}
}
