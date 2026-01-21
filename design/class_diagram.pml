@startuml
package "core.notification" {
  interface NotificationService {
    +send(String, String)
  }
  class DefaultNotificationService {
    -client: MessengerClient
    +send(String, String)
  }
}

package "core.notification.integration" {
  interface MessengerClient
  interface Authentication
  interface MessageSerializer
  interface ErrorHandler

  abstract class NotificationIntegrationFactory {
    +createAuthentication()
    +createMessageSerializer()
    +createErrorHandler()
    +createMessengerClient()
  }

  package "providerA" {
    class ProviderAFactory
    class ProviderAClient
    class ProviderAAuthentication
    class ProviderAMessageSerializer
    class ProviderAErrorHandler
  }

  package "providerB" {
    class ProviderBFactory
    class ProviderBClient
    class ProviderBAuthentication
    class ProviderBMessageSerializer
    class ProviderBErrorHandler
  }
}

NotificationService <|-- DefaultNotificationService
DefaultNotificationService ..> MessengerClient

NotificationIntegrationFactory <|-- ProviderAFactory
NotificationIntegrationFactory <|-- ProviderBFactory

ProviderAFactory --> ProviderAClient : creates
ProviderAFactory --> ProviderAAuthentication
ProviderAFactory --> ProviderAMessageSerializer
ProviderAFactory --> ProviderAErrorHandler

ProviderAClient ..> Authentication
ProviderAClient ..> MessageSerializer
ProviderAClient ..> ErrorHandler

' Аналогично для B (можно опустить или добавить)
@enduml