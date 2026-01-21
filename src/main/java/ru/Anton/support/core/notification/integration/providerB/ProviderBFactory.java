package ru.Anton.support.core.notification.integration.providerB;

import ru.Anton.support.core.notification.integration.NotificationIntegrationFactory;
import ru.Anton.support.core.notification.integration.*;

public class ProviderBFactory extends NotificationIntegrationFactory {
    @Override
    public Authentication createAuthentication() {
        return new ProviderBAuthentication();
    }

    @Override
    public MessageSerializer createMessageSerializer() {
        return new ProviderBMessageSerializer();
    }

    @Override
    public ErrorHandler createErrorHandler() {
        return new ProviderBErrorHandler();
    }

    @Override
    public MessengerClient createMessengerClient() {
        return new ProviderBClient(
                createAuthentication(),
                createMessageSerializer(),
                createErrorHandler()
        );
    }
}