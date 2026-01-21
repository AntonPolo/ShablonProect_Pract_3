package ru.Anton.support.core.notification;

import ru.Anton.support.core.notification.integration.MessengerClient;

public class DefaultNotificationService implements NotificationService {
    private final MessengerClient client;

    public DefaultNotificationService(MessengerClient client) {
        this.client = client;
    }

    @Override
    public void send(String studentId, String message) {
        client.send(studentId, message);
    }
}