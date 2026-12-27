# TP Spring Boot et microservices

Les 18 travaux pratiques du cours « Framework JEE & Microservices ». Chaque dossier contient le code, un README (lancement, tests, différences avec le document) et les résultats dans `screens/`.

| TP | Technologies |
|---|---|
| [TP 2.1 à 2.4 et 2.6 : MCommerce en microservices](tp2-mcommerce) | Config Server, Actuator, Eureka, Gateway, OpenFeign |
| [TP 2.5 : RestTemplate](tp2-5-resttemplate) | RestTemplate, REST, JSP, H2 |
| [TP 2.7 : application réactive avec WebFlux](tp2-7-webflux) | Spring WebFlux, R2DBC, H2, Thymeleaf |
| [TP de synthèse, chapitre 2 : banque en microservices](tp2-synthese-bank-msa) | Config Server, Eureka, Gateway, OpenFeign, Resilience4J |
| [TP 3.1 : JMS avec Artemis embarqué](tp3-1-jms-embedded) | JMS, ActiveMQ Artemis embarqué |
| [TP 3.2 : JMS avec ActiveMQ externe](tp3-2-jms-external) | JMS, ActiveMQ dans Docker, queue, topic, DLQ |
| [TP 3.3 : Kafka](tp3-3-kafka) | Kafka, partitions, consumer groups |
| [TP 4 : Spring Batch](tp4-spring-batch) | Spring Batch, CSV, H2, PDF |
| [TP 9.1 : API REST](tp9-1-rest) | Spring MVC, validation, JSON et XML, profils |
| [TP 9.2 : Spring Data REST](tp9-2-spring-data-rest) | Spring Data REST, projections, OpenAPI |
| [TP 9.3 : GraphQL](tp9-3-graphql) | Spring for GraphQL, GraphiQL |
| [TP 9.4 : gRPC](tp9-4-grpc) | gRPC, Protocol Buffers, 4 modèles de communication |
| [TP 9.5 : SOAP avec JAX-WS](tp9-5-soap) | JAX-WS, WSDL, client généré |
| [TP de synthèse, chapitre 9 : service multi-connecteur](tp9-synthese-multi-connecteur) | REST, SOAP, GraphQL et gRPC sur un même service |

## Prérequis

- JDK 17. Maven n'est pas à installer : chaque projet contient `./mvnw`.
- Docker, pour les TP 3.2 et 3.3. Il est facultatif pour les TP 2.1 à 2.6.

## Compiler un projet

```bash
cd tp9-1-rest
./mvnw clean verify
```

Les projets utilisent souvent les mêmes ports : arrêter un TP avant d'en lancer un autre.

Dans certains résultats enregistrés, les ports sont 18080 à 18095, 18761 ou 19101 : les ports par défaut étaient occupés pendant les tests. Le code utilise les ports du document.
