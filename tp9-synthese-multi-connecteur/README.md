# TP de synthèse, chapitre 9 : service multi-connecteur

Exposer le même service bancaire avec quatre connecteurs. Comme demandé dans le document, le point de départ est le dépôt de l'enseignant [abbouformations/bank-service-graphql](https://github.com/abbouformations/bank-service-graphql) ; les connecteurs REST, SOAP et gRPC sont ajoutés.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw spring-boot:run
```

| Connecteur | Adresse |
|---|---|
| REST (Swagger) | <http://localhost:8080/api/rest/docs-ui> |
| SOAP (WSDL) | <http://localhost:8080/api/soap/BankService?wsdl> |
| GraphQL (GraphiQL) | <http://localhost:8080/graphiql> |
| gRPC | `localhost:4444` |

## Tester

1. Créer un client avec REST.
2. Lui créer un compte avec SOAP.
3. Lire ce compte et faire un virement avec GraphQL.
4. Lire le compte et ses transactions avec gRPC : les quatre connecteurs partagent les mêmes données.

Résultats enregistrés :

- [`1-rest.txt`](screens/1-rest.txt) : appels REST
- [`2-soap.txt`](screens/2-soap.txt) : appels SOAP
- [`3-graphql.txt`](screens/3-graphql.txt) : appels GraphQL
- [`4-grpc.txt`](screens/4-grpc.txt) : appels gRPC

## Captures d'écran

**REST avec Swagger**

![REST avec Swagger](screens/01-swagger-rest.png)

**WSDL du connecteur SOAP**

![WSDL du connecteur SOAP](screens/02-wsdl-soap.png)

**GraphQL avec GraphiQL**

![GraphQL avec GraphiQL](screens/03-graphiql.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Le starter gRPC officiel de Spring Boot remplace `net.devh`.
- `BankGrpcMapper`, écrit à la main, remplace ModelMapper pour les objets gRPC.
- Une erreur métier devient `INVALID_ARGUMENT` en gRPC.
- BloomRPC est remplacé par `grpcurl`, et SoapUI et Postman par `curl`.
