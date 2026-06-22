package com.corebackend.domain.notification;

public record EmailMessage(String to, String subject, String htmlBody) {
}
