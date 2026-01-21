package ru.Anton.support.core.notification;

import ru.Anton.support.core.notification.integration.NotificationIntegrationFactory;
import ru.Anton.support.core.notification.integration.providerA.ProviderAFactory;
import ru.Anton.support.core.notification.integration.providerB.ProviderBFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class NotificationFactoryConfigurator {

    public static NotificationIntegrationFactory getFactory() {
        Properties props = new Properties();
        try (InputStream input = NotificationFactoryConfigurator.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }
            props.load(input);
            String provider = props.getProperty("notificationProvider", "providera").toLowerCase();
            switch (provider) {
                case "providera": return new ProviderAFactory();
                case "providerb": return new ProviderBFactory();
                default: throw new IllegalArgumentException("Unknown notification provider: " + provider);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }
}