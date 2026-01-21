package ru.Anton.support.core.notification.integration.providerA;

import ru.Anton.support.core.notification.integration.Authentication;

public class ProviderAAuthentication implements Authentication {
    @Override
    public String getAuthToken() {
        return "token-A-123";
    }
}