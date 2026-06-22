package com.corebackend.OrchestrationLayer.notification;

import com.corebackend.DataResource.MailProperties;
import com.corebackend.domain.notification.EmailMessage;
import jakarta.mail.MessagingException;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@Profile("prod")
public class SmtpEmailSender implements EmailSender {

	private final JavaMailSender mailSender;
	private final MailProperties mailProperties;

	public SmtpEmailSender(JavaMailSender mailSender, MailProperties mailProperties) {
		this.mailSender = mailSender;
		this.mailProperties = mailProperties;
	}

	@Override
	public void send(EmailMessage message) {
		if (!StringUtils.hasText(message.to())) {
			throw new IllegalArgumentException("Email recipient is required");
		}
		if (!StringUtils.hasText(mailProperties.from())) {
			throw new IllegalStateException("app.mail.from is required for SMTP");
		}

		try {
			var mimeMessage = mailSender.createMimeMessage();
			var helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
			helper.setFrom(mailProperties.from());
			helper.setTo(message.to());
			helper.setSubject(message.subject() != null ? message.subject() : "");
			helper.setText(message.htmlBody() != null ? message.htmlBody() : "", true);
			mailSender.send(mimeMessage);
		}
		catch (MessagingException exception) {
			throw new EmailDeliveryException("Failed to send email to " + message.to(), exception);
		}
	}
}
