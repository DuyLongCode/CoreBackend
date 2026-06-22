package com.corebackend.OrchestrationLayer.notification;

import com.corebackend.domain.notification.EmailMessage;

public interface EmailSender {

	void send(EmailMessage message);
}
