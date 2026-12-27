# TP 2.1 à 2.4 et 2.6 : MCommerce en microservices

Construire une application de vente en microservices. Chaque TP ajoute une étape au même projet.

| TP | Étape | Où |
|---|---|---|
| 2.1 | Configuration centralisée (Spring Cloud Config) | `config-server` (9101), `config-repo`, `microservice-produits` (9001) |
| 2.2 | Actualisation à chaud (Actuator) | `microservice-produits` |
| 2.3 | Annuaire de services (Eureka) | `eureka-server` (9102), 2e instance de produits (9011) |
| 2.4 | Passerelle et filtres (Gateway) | `gateway-service` (9999) |
| 2.6 | Appels entre services (OpenFeign) | `clientui` (8080), `microservice-commandes` (9002), `microservice-paiement` (9003) |

Le TP 2.5 est un projet séparé : [`tp2-5-resttemplate`](../tp2-5-resttemplate).

## Lancer

Prérequis : JDK 17 ou Docker.

Avec Docker, tout démarre en une commande :

```bash
docker compose up -d --build
docker compose down          # à la fin
```

Sans Docker, lancer `./mvnw spring-boot:run` dans chaque dossier, dans cet ordre : `config-server`, `eureka-server`, puis les autres. Pour la 2e instance de produits : `./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=9011`.

`config-server` lit le dossier [`config-repo`](config-repo) de ce dépôt GitHub. Une modification n'a d'effet qu'après un `git push`. La variable `CONFIG_REPO_URI` permet d'utiliser un autre dépôt Git. Les autres services ont besoin de `config-server` pour démarrer, y compris pour leurs tests.

## Tester

1. TP 2.1 : <http://localhost:9101/microservice-produits/default> affiche la configuration ; <http://localhost:9001/Produits> renvoie 5 produits (`limitDeProduits`).
2. TP 2.2 : changer `limitDeProduits` dans Git, puis `curl -X POST http://localhost:9001/actuator/refresh` : le nombre de produits change sans redémarrage.
3. TP 2.3 : <http://localhost:9102> montre les services et les deux instances de produits.
4. TP 2.4 : <http://localhost:9999/microservice-produits/Produits> passe par la gateway, et `MyLogFilter` écrit l'URL dans le journal.
5. TP 2.6 : sur <http://localhost:8080>, choisir un produit, commander, puis payer. La commande passe à « payée ».

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Services dans Eureka, avec deux instances de produits**

![Services dans Eureka, avec deux instances de produits](screens/01-eureka.png)

**Produit à travers la gateway**

![Produit à travers la gateway](screens/02-gateway-produit.png)

**Interface : produits**

![Interface : produits](screens/03-clientui-accueil.png)

**Interface : détail**

![Interface : détail](screens/04-clientui-produit.png)

**Interface : paiement**

![Interface : paiement](screens/05-clientui-paiement.png)

**Interface : confirmation**

![Interface : confirmation](screens/06-clientui-confirmation.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Spring Cloud Gateway (`GlobalFilter`) remplace Zuul, qui n'est plus maintenu.
- `spring.config.import` remplace `bootstrap.properties`.
- Les clients Feign passent par Eureka, sans `url` fixe : les appels sont répartis entre les instances.
- `MyResponseFilter`, qui force le code 400, est désactivé après le test (`ACTIVE = false`).
