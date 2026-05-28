package it.org.samearch.metadomain.service.util;

import org.springframework.test.web.servlet.client.RestTestClient;

public abstract class AbstractTestClient {

	protected final RestTestClient restClient;
	protected final String apiBaseUrl;

	protected AbstractTestClient(RestTestClient restClient, String apiBaseUrl) {
		this.restClient = restClient;
		this.apiBaseUrl = apiBaseUrl;
	}

}
