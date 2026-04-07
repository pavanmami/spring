package com.hulkhiretech.payments.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.service.interfaces.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {
	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(PaymentServiceImpl.class);
	//private final HttpServiceEngine httpServiceEngine;
	

	/**
	 * make rest api call to stripe create session api
	 * prepare the request data to call stripe
	 * url,post,form encoded request data,basic auth header
	 * what spring boot library is available to make rest api call
	 * how to use rest client to make api call to stripe
	 * response handling both success and failure	
	 */	
	

	
	@Override
	public String createPayment() {
		
		logger.info("Creating a new payment in PaymentServiceImpl...");
		 
		return "Payment created with ID: 12345";
		
		
	}

}
