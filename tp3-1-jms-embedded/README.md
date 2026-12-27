# TP 3.1 : JMS avec Artemis embarqué

Envoyer et recevoir un objet Java `Email` de façon asynchrone avec `JmsTemplate` et `@JmsListener`. Le broker Artemis tourne dans l'application : rien à installer.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw spring-boot:run
```

## Tester

1. Au démarrage, l'application envoie un `Email` puis le `Receiver` l'affiche dans la console.

Résultats enregistrés :

- [`console.txt`](screens/console.txt) : sortie console

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Aucune interface web : la preuve d'exécution est la sortie console enregistrée.
