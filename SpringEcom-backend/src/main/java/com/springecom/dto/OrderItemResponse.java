package com.springecom.dto;

public record OrderItemResponse(
		String productName,
		int quantity,
		double totalPrice
		) {

}
