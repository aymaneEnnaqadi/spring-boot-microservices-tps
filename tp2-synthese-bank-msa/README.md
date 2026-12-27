# TP de synthèse, chapitre 2 : banque en microservices

Développer une application bancaire en microservices avec Spring Cloud.

| Service | Port | Rôle |
|---|---|---|
| `discovery-service` | 8761 | Annuaire Eureka |
| `config-service` | 8888 | Configuration centralisée |
| `gateway-service` | 9999 | Point d'entrée unique |
| `customer-service` | 8084 | Gestion des clients |
| `account-service` | 8083 | Comptes ; appelle `customer-service` avec OpenFeign, protégé par un circuit breaker |

## Lancer

Prérequis : JDK 17.

Démarrer les services dans cet ordre, chacun dans son terminal :

```bash
cd discovery-service && ./mvnw spring-boot:run
cd config-service    && ./mvnw spring-boot:run
cd gateway-service   && ./mvnw spring-boot:run
cd customer-service  && ./mvnw spring-boot:run
cd account-service   && ./mvnw spring-boot:run
```

`config-service` lit le dossier [`bank-config`](bank-config) de ce dépôt GitHub. Pour utiliser un autre dépôt Git, définir la variable `CONFIG_REPO_URI`. La gateway peut mettre jusqu'à 30 s à voir un nouveau service.

## Tester

1. <http://localhost:8761> : les services sont enregistrés.
2. <http://localhost:8888/account-service/default> : configuration servie par le Config Server.
3. <http://localhost:9999/CUSTOMER-SERVICE/customers> : clients à travers la gateway.
4. <http://localhost:9999/ACCOUNT-SERVICE/api/accounts> puis `/api/accounts/{id}` : le compte contient son client.
5. Modifier `customer-service.properties` dans Git, puis `curl -X POST http://localhost:8084/actuator/refresh` : `/configTest` renvoie la nouvelle valeur.
6. Arrêter `customer-service` et rappeler le même compte : la méthode de repli répond « Source not available ».

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Eureka au démarrage**

![Eureka au démarrage](screens/01-eureka-vide.png)

**Eureka avec tous les services**

![Eureka avec tous les services](screens/02-eureka-tous-les-services.png)

**Swagger de customer-service**

![Swagger de customer-service](screens/03-swagger-customer.png)

**Clients à travers la gateway**

![Clients à travers la gateway](screens/04-gateway-customers.png)

**Compte avec son client (OpenFeign)**

![Compte avec son client (OpenFeign)](screens/05-gateway-compte-avec-client.png)

**Réponse de repli (circuit breaker)**

![Réponse de repli (circuit breaker)](screens/06-circuit-breaker.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Spring Cloud 2026.0.0 ; les packages sont unifiés sous `ma.formations.msa`.
- La configuration est dans ce dépôt, pas dans celui du document.
- `account-service` réessaie au démarrage (20 essais, toutes les 3 s), car le cache Eureka peut mettre 30 s à connaître `customer-service`.
- La méthode de repli journalise la cause de l'erreur ; un client inconnu renvoie 404.
