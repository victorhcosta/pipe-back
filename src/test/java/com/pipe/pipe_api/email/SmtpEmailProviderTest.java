package com.pipe.pipe_api.email;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import jakarta.mail.internet.MimeMessage;

@ExtendWith(MockitoExtension.class)
class SmtpEmailProviderTest {

	@Mock
	private JavaMailSender mailSender;

	@Mock
	private MimeMessage mimeMessage;

	@InjectMocks
	private SmtpEmailProvider provider;

	@Test
	void sendsTextEmail() throws Exception {
		when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

		provider.send(new EmailMessage("user@example.local", "Hello", "body", null));

		verify(mailSender).send(mimeMessage);
	}

	@Test
	void sendsHtmlEmail() throws Exception {
		when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

		provider.send(new EmailMessage("user@example.local", "Hello", "text", "<b>html</b>"));

		verify(mailSender).send(mimeMessage);
	}

	@Test
	void propagatesDeliveryFailure() throws Exception {
		when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
		doThrow(new RuntimeException("boom")).when(mailSender).send(mimeMessage);

		assertThatThrownBy(() -> provider.send(
				new EmailMessage("user@example.local", "Hello", "body", null)))
			.isInstanceOf(EmailDeliveryException.class)
			.hasMessageContaining("user@example.local");

		verify(mailSender).send(mimeMessage);
	}
}
