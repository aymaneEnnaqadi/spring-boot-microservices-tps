# TP 9.5 : SOAP avec JAX-WS

Développer un service web SOAP d'articles (`tpjaxws`) et un client Maven généré depuis son WSDL (`tpjaxwsclientwithmaven`).

## Lancer

Prérequis : JDK 17.

```bash
cd tpjaxws && ./mvnw clean package
```

Dans l'IDE, lancer `ma.formations.soap.Main` ; WSDL : <http://localhost:9999/ecommerce?wsdl>. Ensuite, serveur démarré :

```bash
cd tpjaxwsclientwithmaven && ./mvnw clean verify
```

## Tester

1. Ouvrir le WSDL.
2. Appeler `getAll`, `getById`, `saveArticle` et `deleteById`.
3. Lancer les tests du client ; ils sont ignorés si le serveur est arrêté.

Résultats enregistrés :

- [`tests-client.txt`](screens/tests-client.txt) : résultat des tests du client
- [`tests-soap.txt`](screens/tests-soap.txt) : requêtes et réponses SOAP

## Captures d'écran

**WSDL**

![WSDL](screens/01-wsdl.png)

## Différences avec le document

- Versions récentes des bibliothèques, Java 17 (projets Maven sans Spring Boot).
- La partie 2 du document (client généré par le plugin d'IntelliJ Ultimate) n'est pas faite : le client Maven de la partie 3 joue le même rôle.
- Le client est généré depuis une copie locale du WSDL (`src/main/wsdl`), donc il compile sans serveur.
- SoapUI est remplacé par des commandes `curl` enregistrées.
