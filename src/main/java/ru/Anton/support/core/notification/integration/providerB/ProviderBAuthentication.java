package ru.Anton.support.core.notification.integration.providerB;

import ru.Anton.support.core.notification.integration.Authentication;

public class ProviderBAuthentication implements Authentication {
    @Override
    public String getAuthToken() {
        return "token-B-123";
    }
}