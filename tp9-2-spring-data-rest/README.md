# TP 9.2 : Spring Data REST

Exposer des repositories JPA (`Article`, `Categorie`) en API REST sans écrire de contrôleur, avec une projection et une recherche.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw spring-boot:run
```

Swagger : <http://localhost:8080/docs-ui>. Console H2 : <http://localhost:8080/h2> (`jdbc:h2:mem:testdb`, `sa`).

## Tester

1. `GET /ecommerce` et `GET /ecommerce/1`.
2. `POST /ecommerce` et `POST /categories`.
3. `GET /ecommerce/1?projection=articleDTO`.
4. `GET /ecommerce/search/byCategorie?categorie=CATEGORIE_1`.
5. `PUT /ecommerce/6/categorie` avec `Content-Type: text/uri-list` : rattache l'article à une catégorie.

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Swagger**

![Swagger](screens/01-swagger-ui.png)

**Exécution de GET /categories**

![Exécution de GET /categories](screens/02-swagger-get-categories.png)

**Table ARTICLE dans H2**

![Table ARTICLE dans H2](screens/03-h2-article.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- La projection accepte un article sans catégorie (`target.categorie?.categorie`).
- `@Getter` / `@Setter` remplacent `@Data` sur les entités, pour éviter une boucle entre `Article` et `Categorie`.
