package ru.Anton.support.core.notification.integration.providerB;

import ru.Anton.support.core.notification.integration.Authentication;
import ru.Anton.support.core.notification.integration.ErrorHandler;
import ru.Anton.support.core.notification.integration.MessageSerializer;
import ru.Anton.support.core.notification.integration.MessengerClient;

public class ProviderBClient implements MessengerClient {
    private final Authentication auth;
    private final MessageSerializer serializer;
    private final ErrorHandler errorHandler;

    public ProviderBClient(Authentication auth, MessageSerializer serializer, ErrorHandler errorHandler) {
        this.auth = auth;
        this.serializer = serializer;
        this.errorHandler = errorHandler;
    }

    @Override
    public void send(String studentId, String message) {
        try {
            String token = auth.getAuthToken(); // используется
            String payload = serializer.serialize(message); // используется
            // Имитация отправки — без реального вызова
        } catch (Exception e) {
            errorHandler.handle(e);
        }
    }
}