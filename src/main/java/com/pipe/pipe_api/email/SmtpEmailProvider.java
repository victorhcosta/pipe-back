package com.pipe.pipe_api.email;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;

/**
 * SMTP-based {@link EmailProvider} implementation backed by Spring Mail
 * ({@link JavaMailSender}).
 * <p>
 * SMTP connection details are externalized through Spring Mail properties
 * ({@code spring.mail.*}) and are environment-specific: Mailpit for local
 * development, an SMTP-compatible provider in production.
 */
@Component
public class SmtpEmailProvider implements EmailProvider {

	private final JavaMailSender mailSender;
	private final String from;

	public SmtpEmailProvider(JavaMailSender mailSender,
			@Value("${spring.mail.from:}") String from) {
		this.mailSender = mailSender;
		this.from = from;
	}

	@Override
	public void send(EmailMessage message) {
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		try {
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,
					hasHtml(message), "UTF-8");
			if (from != null && !from.isBlank()) {
				helper.setFrom(from);
			}
			helper.setTo(message.recipient());
			helper.setSubject(message.subject());
			String text = message.body() == null ? "" : message.body();
			if (hasHtml(message)) {
				helper.setText(text, message.htmlBody());
			} else {
				helper.setText(text);
			}
			mailSender.send(mimeMessage);
		} catch (Exception ex) {
			// Any mail failure (SMTP connection, authentication, invalid
			// recipient, ...) is surfaced as an EmailDeliveryException so
			// callers can decide whether an operation should fail because of
			// email. Email delivery must not block business operations.
			throw new EmailDeliveryException(
					"Failed to send email to " + message.recipient(), ex);
		}
	}

	private static boolean hasHtml(EmailMessage message) {
		return message.htmlBody() != null && !message.htmlBody().isBlank();
	}
}
