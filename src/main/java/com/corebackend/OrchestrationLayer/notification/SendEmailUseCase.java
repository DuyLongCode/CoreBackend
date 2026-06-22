package com.corebackend.OrchestrationLayer.notification;

import com.corebackend.domain.notification.EmailMessage;
import org.springframework.stereotype.Service;

@Service
public class SendEmailUseCase {

	private final EmailSender emailSender;

	public SendEmailUseCase(EmailSender emailSender) {
		this.emailSender = emailSender;
	}

	public void send(EmailMessage message) {
		emailSender.send(message);
	}
}
