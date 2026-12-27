# TP 9.3 : GraphQL

Développer une API GraphQL bancaire : clients, comptes, virements et historique des transactions.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw spring-boot:run
```

GraphiQL : <http://localhost:8080/graphiql>. Console H2 : <http://localhost:8080/h2>.

## Tester

1. Requêtes : `customers`, `customerByIdentity`, `bankAccounts`, `bankAccountByRib`, `getTransactions`.
2. Mutations : `createCustomer`, `addBankAccount`, `addWirerTransfer`.
3. Créer deux fois le même client : l'erreur métier est renvoyée dans `errors`.

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Requête customers**

![Requête customers](screens/01-graphiql-customers.png)

**Virement**

![Virement](screens/02-graphiql-virement.png)

**Erreur métier**

![Erreur métier](screens/03-graphiql-erreur-metier.png)

**Comptes dans H2**

![Comptes dans H2](screens/04-h2-comptes.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Les requêtes Postman sont remplacées par GraphiQL et par des commandes `curl` enregistrées.
