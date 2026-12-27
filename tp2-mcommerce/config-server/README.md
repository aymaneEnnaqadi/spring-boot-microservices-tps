# Spring Cloud Config Server

[Français](#français) · [English](#english)

[config-repo](../config-repo) → [config-server](../config-server) → [microservice-produits](../microservice-produits)

## Français

Ce serveur Spring Boot fournit au microservice de produits sa configuration sur le port 9101. Il lit la branche `main` du [dépôt de configuration](../config-repo).

### Lancer le serveur

Utilisez Java 17 et une connexion Internet pour les dépendances Maven et l’accès à GitHub. Depuis la racine du projet, lancez les tests puis le serveur.

```sh
./mvnw test
./mvnw spring-boot:run
```

Dans un second terminal, demandez la configuration du profil `default`.

```sh
curl -fsS http://localhost:9101/microservice-produits/default
```

Vérifiez que `propertySources` contient une source nommée d’après `microservice-produits.properties` et que sa clé `mes-configs.limitDeProduits` correspond à la valeur sur GitHub. Laissez le serveur actif et démarrez le [microservice de produits](../microservice-produits).

## English

This Spring Boot server provides configuration to the product service on port 9101. It reads the `main` branch of the [configuration repository](../config-repo).

### Run the server

Use Java 17 and an internet connection for Maven dependencies and GitHub access. From the project root, run the tests and start the server.

```sh
./mvnw test
./mvnw spring-boot:run
```

In a second terminal, request the configuration for the `default` profile.

```sh
curl -fsS http://localhost:9101/microservice-produits/default
```

Check that `propertySources` includes a source named after `microservice-produits.properties` and that its `mes-configs.limitDeProduits` value matches GitHub. Keep the server running and start the [product service](../microservice-produits).
