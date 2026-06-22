package com.corebackend.OrchestrationLayer.notification;

import com.corebackend.domain.notification.EmailMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
class SendEmailUseCaseTest {

	@Autowired
	SendEmailUseCase sendEmailUseCase;

	@Test
	void sendsViaLoggingAdapterInDefaultProfile() {
		assertDoesNotThrow(() -> sendEmailUseCase.send(
				new EmailMessage("dev@example.com", "Test", "<p>Hello</p>")));
	}
}
