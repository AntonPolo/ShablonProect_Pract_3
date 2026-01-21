package ru.Anton.support.core.notification.integration.providerB;

import ru.Anton.support.core.notification.integration.MessageSerializer;

public class ProviderBMessageSerializer implements MessageSerializer {
    @Override
    public String serialize(String content) {
        return "[PROVIDER_B] " + content;
    }
}