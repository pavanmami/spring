package com.hulkhiretech.payments.http;

import java.net.http.HttpResponse;

public class HttpServiceEngine {
	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(HttpServiceEngine.class);
	
	public HttpResponse executeRequest(HttpRequest request) {
		logger.info("Executing HTTP request to URL: {}", request.getUrl());
		// Simulate HTTP request execution and response
		HttpResponse response = new HttpResponse();
		response.setStatusCode(200);
		response.setBody("Simulated response body for URL: " + request.getUrl());
		return response;
		
		
	}

}
