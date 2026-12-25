package com.pipe.pipe_api.email;

/**
 * Thrown when an {@link EmailProvider} cannot deliver a message.
 */
public class EmailDeliveryException extends RuntimeException {

	public EmailDeliveryException(String message, Throwable cause) {
		super(message, cause);
	}
}
