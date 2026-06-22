package com.corebackend.OrchestrationLayer.notification;

import com.corebackend.domain.notification.EmailMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!prod")
public class LoggingEmailSender implements EmailSender {

	private static final Logger log = LoggerFactory.getLogger(LoggingEmailSender.class);

	@Override
	public void send(EmailMessage message) {
		log.info("Email to={} subject={} bodyLength={}",
				message.to(),
				message.subject(),
				message.htmlBody() != null ? message.htmlBody().length() : 0);
	}
}
