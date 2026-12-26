package com.pipe.pipe_api.email;

/**
 * Provider-independent contract for sending transactional emails.
 * <p>
 * Implementations are selected per environment (SMTP locally, an external
 * provider in production) and must not couple business code to a provider SDK.
 */
public interface EmailProvider {

	/**
	 * Sends the given email message.
	 *
	 * @param message the message to send, never {@code null}
	 * @throws EmailDeliveryException if the message cannot be delivered
	 */
	void send(EmailMessage message);
}
