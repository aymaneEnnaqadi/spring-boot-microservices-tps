# TP 9.1 : API REST

Développer une API REST d'articles (GET, POST, PUT, DELETE) en JSON et XML, avec validation, gestion des erreurs, profils et tests unitaires et d'intégration.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw clean package
java -jar target/*.war                                 # http://localhost:7777
java -jar target/*.war --spring.profiles.active=prod   # http://localhost:9999
```

Le profil `integ` utilise le port 8888.

## Tester

1. `GET /api/articles/all` avec `Accept: application/json`, puis `application/xml`.
2. `GET /api/articles/id/1` et `GET /api/articles?id=2`.
3. `POST /api/articles/create` : 201, ou 400 avec la liste des erreurs si les données sont invalides.
4. `PUT /api/articles/update/5`, puis `DELETE /api/articles/delete/5`.
5. `DELETE /api/articles/delete/99` : 406, l'article n'existe pas.
6. Déployer le WAR dans Tomcat 11 (image Docker `tomcat:11-jdk17`).

Résultats enregistrés :

- [`deploiement-tomcat.txt`](screens/deploiement-tomcat.txt) : déploiement du WAR dans Tomcat
- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Article 1**

![Article 1](screens/01-article-1.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- `update` remplace l'article au lieu d'en ajouter une copie.
- La lecture d'un article inexistant renvoie 404.
- Tomcat 11 remplace Tomcat 10 : Spring Boot 4 demande Servlet 6.1.
- `@MockitoBean` remplace `@MockBean`, supprimé de Spring Boot 4.
- Les requêtes Postman sont remplacées par des commandes `curl` enregistrées.
