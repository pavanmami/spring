package com.hulkhiretech.payments.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.service.interfaces.PaymentService;

@RestController
@RequestMapping("/v1/payments")
//@RequiredArgsConstructor
public class PaymentController {
	
	private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);
	private final PaymentService paymentService;
	public PaymentController(PaymentService paymentService) {
	    this.paymentService = paymentService;
	}
	@PostMapping
	public String createPayment() {
		
		logger.info("Creating a new payment...");
		
		String result = paymentService.createPayment();
		
		logger.info("Payment creation result: {}", result);
		
		return "Payment created successfully!" + result;
	}
	

}
