# TP 2.7 : application réactive avec WebFlux

Réaliser une application réactive : un back-end REST (`webclient-back`, WebFlux + R2DBC + H2) et un front-end Thymeleaf (`webclient-front`) qui l'appelle avec `WebClient`.

## Lancer

Prérequis : JDK 17.

```bash
# Terminal 1 : back-end sur http://localhost:8080
cd webclient-back && ./mvnw spring-boot:run
# Terminal 2 : front-end sur http://localhost:8081
cd webclient-front && ./mvnw spring-boot:run
```

## Tester

1. Ouvrir <http://localhost:8081> : la liste des employés s'affiche.
2. Ajouter, modifier puis supprimer un employé depuis l'interface.
3. Appeler le back-end : `curl -N http://localhost:8080/employees` (flux d'événements `text/event-stream`).
4. Appeler `/test1`, `/test2`, `/test3` et `/test` pour comparer les types `Mono` et `Flux` et le thread utilisé.

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Liste des employés**

![Liste des employés](screens/01-liste.png)

**Formulaire d'ajout**

![Formulaire d'ajout](screens/02-ajout.png)

**Liste après ajout**

![Liste après ajout](screens/03-apres-ajout.png)

**Modification**

![Modification](screens/04-modification.png)

**Liste après suppression**

![Liste après suppression](screens/05-apres-suppression.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Les écritures renvoient un `Mono` au lieu d'appeler `.subscribe()` : la liste est donc à jour après la redirection.
- Le front-end est un jar, sans `@EnableWebFlux` (qui désactive la configuration automatique de Spring Boot).
- Les liens Bootstrap sont absolus (`@{/webjars/...}`) pour fonctionner aussi sur `/edit/{id}`.
