package ru.Anton.support.core.notification.integration.providerA;

import ru.Anton.support.core.notification.integration.MessageSerializer;

public class ProviderAMessageSerializer implements MessageSerializer {
    @Override
    public String serialize(String content) {
        return "[PROVIDER_A] " + content;
    }
}