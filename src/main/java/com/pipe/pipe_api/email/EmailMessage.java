package com.pipe.pipe_api.email;

/**
 * A transactional email to be sent by an {@link EmailProvider}.
 * <p>
 * Keep this a plain data carrier: providers decide how to render and deliver it.
 */
public record EmailMessage(String recipient, String subject, String body, String htmlBody) {
}
