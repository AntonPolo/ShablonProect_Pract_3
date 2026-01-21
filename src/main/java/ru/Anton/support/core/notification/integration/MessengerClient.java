package ru.Anton.support.core.notification.integration;

// КлиентМессенджера
public interface MessengerClient {
    void send(String studentId, String message);
}
