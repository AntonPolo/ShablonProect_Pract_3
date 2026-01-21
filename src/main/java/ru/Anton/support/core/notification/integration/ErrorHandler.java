package ru.Anton.support.core.notification.integration;

// ОбработчикОшибок
public interface ErrorHandler {
    void handle(Exception e);
}
