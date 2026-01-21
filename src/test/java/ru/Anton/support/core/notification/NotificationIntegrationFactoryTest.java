package ru.Anton.support.core.notification;

import org.junit.jupiter.api.Test;
import ru.Anton.support.core.notification.integration.NotificationIntegrationFactory;
import ru.Anton.support.core.notification.integration.providerA.ProviderAFactory;
import ru.Anton.support.core.notification.integration.providerB.ProviderBFactory;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationIntegrationFactoryTest {

    @Test
    public void testProviderACreatesOnlyAComponents() {
        NotificationIntegrationFactory factory = new ProviderAFactory();
        assertTrue(factory.createAuthentication().getClass().getSimpleName().contains("ProviderA"));
        assertTrue(factory.createMessageSerializer().getClass().getSimpleName().contains("ProviderA"));
    }

    @Test
    public void testProviderBCreatesOnlyBComponents() {
        NotificationIntegrationFactory factory = new ProviderBFactory();
        assertTrue(factory.createAuthentication().getClass().getSimpleName().contains("ProviderB"));
        assertTrue(factory.createMessageSerializer().getClass().getSimpleName().contains("ProviderB"));
    }

    @Test
    public void testProviderASerializerFormat() {
        NotificationIntegrationFactory factory = new ProviderAFactory();
        String result = factory.createMessageSerializer().serialize("test");
        assertEquals("[PROVIDER_A] test", result);
    }

    @Test
    public void testProviderBSerializerFormat() {
        NotificationIntegrationFactory factory = new ProviderBFactory();
        String result = factory.createMessageSerializer().serialize("test");
        assertEquals("[PROVIDER_B] test", result);
    }
}
