package ru.Anton.support.core.notification.integration;

public abstract class NotificationIntegrationFactory {
    public abstract Authentication createAuthentication();
    public abstract MessageSerializer createMessageSerializer();
    public abstract ErrorHandler createErrorHandler();
    public abstract MessengerClient createMessengerClient();
}
