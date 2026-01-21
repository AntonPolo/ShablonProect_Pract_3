package ru.Anton.support.core.notification.integration.providerA;

import ru.Anton.support.core.notification.integration.NotificationIntegrationFactory;
import ru.Anton.support.core.notification.integration.*;

public class ProviderAFactory extends NotificationIntegrationFactory {
    @Override
    public Authentication createAuthentication() {
        return new ProviderAAuthentication();
    }

    @Override
    public MessageSerializer createMessageSerializer() {
        return new ProviderAMessageSerializer();
    }

    @Override
    public ErrorHandler createErrorHandler() {
        return new ProviderAErrorHandler();
    }

    @Override
    public MessengerClient createMessengerClient() {
        return new ProviderAClient(
                createAuthentication(),
                createMessageSerializer(),
                createErrorHandler()
        );
    }
}
