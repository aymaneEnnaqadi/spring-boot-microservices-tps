# TP 2.1 · Spring Cloud Config

[Français](#français) · [English](#english)

## Français

### Six produits en base, trois à l’écran

Imagine un entretien. Tu viens de montrer ton API. Le recruteur regarde la réponse et demande **« Où sont passés les trois autres produits ? »**

Tu peux répondre en une phrase. **H2 contient six lignes, Java en charge six et le contrôleur en renvoie trois.** Le chiffre vient d’un fichier Git chargé au démarrage. Pour le prouver, suivons deux trajets différents, celui de la configuration et celui d’une requête HTTP.

### Le trajet du 3

Au départ, on pouvait écrire `.limit(3)` dans le contrôleur. Pour afficher quatre produits, il aurait fallu modifier et reconstruire l’application. Dans la [première version](https://github.com/aymaneEnnaqadi/microservice-produits/tree/local-config), le nombre vit dans `application.properties`. Il reste toutefois dans le projet qui produit le JAR.

Le TP 2.1 va plus loin. On déplace ce réglage dans [microservice-produits.properties](../config-repo/microservice-produits.properties). Git garde l’historique des changements. Le [Config Server](../config-server) expose ces valeurs par HTTP grâce à `@EnableConfigServer`. Le microservice peut alors charger un nouveau réglage sans reconstruire son JAR.

```mermaid
sequenceDiagram
    participant P as microservice-produits
    participant C as Config Server (9101)
    participant G as GitHub
    P->>C: GET /microservice-produits/default
    C->>G: main
    G-->>C: microservice-produits.properties
    C-->>P: propertySources + version
```

Pourquoi garder deux lignes dans [le fichier local](src/main/resources/application.properties) ? Avant de lire la configuration distante, le client doit connaître son nom et l’adresse du serveur.

```properties
spring.application.name=microservice-produits
spring.config.import=configserver:http://localhost:9101
```

Dans `/microservice-produits/default`, la première partie identifie l’application. `default` est le profil utilisé ici. La branche Git est `main`. Le client reçoit notamment son port `9001`, les paramètres H2 et `mes-configs.limitDeProduits=3`. L’import est obligatoire. Si le serveur est indisponible au démarrage, le client échoue. C’est la raison de l’ordre de lancement.

**Qui a inventé `mes-configs` ?** Nous. Spring Boot connaît déjà `server.port`. Pour notre propre clé, [ApplicationPropertiesConfiguration](src/main/java/com/mproduits/configurations/ApplicationPropertiesConfiguration.java) associe le préfixe `mes-configs` au champ `limitDeProduits`.

```java
@Component
@ConfigurationProperties(prefix = "mes-configs")
@Getter
@Setter
public class ApplicationPropertiesConfiguration {
    private int limitDeProduits;
}
```

`@Component` confie l’objet à Spring. On appelle cet objet un *bean*. `@ConfigurationProperties` demande à Spring de convertir le texte `3` en entier et de renseigner le champ. Lombok génère les accesseurs pendant la compilation. Plus tard, `getLimitDeProduits()` lit une valeur en mémoire. Aucun appel à GitHub n’est nécessaire à chaque requête.

### Le trajet d’un produit

Au démarrage, Spring Boot appelle `run()` dans [ServiceProduct](src/main/java/com/mproduits/service/ServiceProduct.java), qui implémente `CommandLineRunner`. Cette méthode ajoute six produits de démonstration. L’ordinateur Dell, la souris et les quatre autres sont recréés à chaque nouveau démarrage de la base H2 en mémoire.

[Product](src/main/java/com/mproduits/model/Product.java) décrit la correspondance entre un objet et une ligne. `@Entity` rend la classe persistante, `@Id` désigne la clé primaire et `@GeneratedValue` délègue la génération de l’identifiant. Le `0` du constructeur est la valeur initiale d’un `int`. Hibernate attribue l’identifiant lors de la persistance.

Pourquoi [ProductDao](src/main/java/com/mproduits/dao/ProductDao.java) fonctionne-t-il avec un corps vide ?

```java
public interface ProductDao extends JpaRepository<Product, Integer> {
}
```

`Product` désigne l’entité et `Integer` le type de sa clé. Spring Data JPA crée une implémentation à l’exécution pour les méthodes héritées comme `findAll()` et `save()`. JPA définit les règles de persistance, Hibernate les implémente et H2 exécute le SQL. Dans la console H2, choisis `jdbc:h2:mem:testdb` puis exécute `SELECT COUNT(*) FROM PRODUCT`. Tu dois obtenir **6**.

### Quand le navigateur appelle GET /Produits

`@RestController` permet à Spring MVC de transformer la liste en JSON. `@GetMapping` associe l’URL à la méthode. Voici le passage décisif du [contrôleur](src/main/java/com/mproduits/controller/ProductController.java).

```java
List<Product> products = serviceProduct.findAll();
return products.stream()
        .limit(appProperties.getLimitDeProduits())
        .toList();
```

1. Le contrôleur demande les produits à `IServiceProduct`. `ServiceProduct` délègue à `ProductDao`.
2. `findAll()` charge les six lignes. La requête SQL est déjà terminée quand le flux Java commence.
3. `limit(3)` garde au maximum trois éléments. `toList()` construit la réponse. Aucune ligne n’est supprimée.

**Qui appelle le constructeur ?** Spring. Lombok génère le constructeur à partir des champs `final` avec `@RequiredArgsConstructor`. Spring y injecte le service et la configuration. Le service reçoit son dépôt de la même façon. Pour un test unitaire, on peut fournir un faux service au contrôleur sans lancer H2.

**Question piège.** Si la liste est limitée à trois, peut-on demander `/Produits/6` ? Oui, si cet identifiant existe. Cette route suit un autre chemin. `@PathVariable` extrait l’identifiant et `findById` renvoie un `Optional<Product>`. S’il est vide, `orElseThrow` crée une [ProductNotFoundException](src/main/java/com/mproduits/exceptions/ProductNotFoundException.java). `@ResponseStatus` donne le statut HTTP 404. La page Whitelabel est simplement la présentation HTML de l’erreur.

### Une démo en deux minutes

Avec Java 17, démarre `ConfigServerApplication`, puis `MicroserviceProduitsApplication` dans IntelliJ. Le [pom.xml](pom.xml) fixe Spring Boot 4.2.0 et importe la gestion des versions Spring Cloud 2026.0.0. Le starter Config Client permet l’import distant. Si IntelliJ souligne tous les imports Spring, compare avec `./mvnw test` avant de modifier le code.

```sh
curl -sS http://localhost:9101/microservice-produits/default
curl -sS http://localhost:9001/Produits
curl -sS http://localhost:9001/Produits/1
curl -i http://localhost:9001/Produits/2000
curl -sS http://localhost:9001/actuator/health
```

Lors de la vérification du TP 2.1, le serveur annonçait `3`, la liste comptait trois éléments, le produit 1 était `Laptop`, le produit 2000 donnait `404` et Actuator indiquait `UP`. Pour expliquer une différence, regarde d’abord `propertySources` et `version` dans la première réponse. Compare cette version Git à celle du message `Located environment` au démarrage du client.

Les deux tests Maven vérifient le chargement du contexte et [la persistance](src/test/java/com/mproduits/ProductPersistenceTests.java). Dans ce dernier test, `flush()` envoie les écritures SQL et `clear()` détache les objets. La relecture vérifie donc davantage qu’une simple référence en mémoire. Les contrôles HTTP ci-dessus restent manuels. Un prochain test pourrait vérifier le nombre d’éléments JSON et le statut 404.

### En entretien, commence par la décision

> J’ai développé une API de produits avec Spring Boot et Spring Data JPA. Je voulais changer la taille de la liste sans reconstruire l’application. J’ai donc placé ce réglage dans Git et configuré Spring Cloud Config pour le fournir au démarrage. J’ai vérifié le résultat en comparant les six lignes H2 aux trois produits renvoyés. Le principal compromis est une dépendance au serveur de configuration au démarrage. La prochaine étape consiste à actualiser la valeur pendant l’exécution.

**Et avec un million de lignes ?** `findAll()` chargerait un million d’objets pour en renvoyer trois. Je demanderais une page triée par identifiant au dépôt avec `PageRequest.of(0, limit, Sort.by("id"))`. Je validerais d’abord une limite positive et bornée. Sans tri explicite, l’ordre des résultats n’est pas garanti.

**As-tu construit une API CRUD complète ?** Le service possède des méthodes d’écriture. Le contrôleur expose deux routes de lecture. Pour pouvoir annoncer une API CRUD complète, il faudrait exposer et tester les opérations de création, de modification et de suppression.

**Que changerais-tu en production ?** Je remplacerais H2 en mémoire par une base persistante, réserverais les six insertions au profil de démonstration et utiliserais `BigDecimal` pour les prix. Un redémarrage avec une base persistante pourrait sinon ajouter des doublons. Les secrets resteraient hors du dépôt public.

### TP 2.2 · Le serveur dit quatre, le client dit trois

Garde les deux applications ouvertes. Dans le dépôt de configuration, passe la limite de `3` à `4` sur `main`. Relance les deux premières commandes de la démo. Attends que la première réponse indique `4`. Combien de produits vois-tu dans la deuxième ?

Le client devrait encore en renvoyer trois. Il a chargé sa configuration au démarrage. Un commit Git ne déclenche aucune actualisation chez ce client. Dans le TP suivant, on exposera `health,refresh` en local, on étudiera `@RefreshScope` et on testera `POST /actuator/refresh`. La preuve attendue sera une liste de quatre produits sans redémarrage. Actuator est déjà une dépendance du service.

**À refaire sans notes.** Dessine les deux trajets et explique à quel moment le nombre 3 traverse le réseau, puis à quel moment il réduit la liste.

---

## English

### Six products in the database, three on screen

Imagine showing your API in an interview. The interviewer looks at the response and asks **“Where did the other three products go?”**

The short answer is that **H2 holds six rows, Java loads six, and the controller returns three.** The number comes from a Git file loaded at startup. To prove it, follow two separate paths through the system, one for configuration and one for HTTP requests.

### The journey of the number 3

We could have written `.limit(3)` in the controller. Showing four products would then require editing and rebuilding the application. In the [first snapshot](https://github.com/aymaneEnnaqadi/microservice-produits/tree/local-config), the number lives in `application.properties`. That file still belongs to the project that builds the JAR.

Lab 2.1 moves that setting into [microservice-produits.properties](../config-repo/microservice-produits.properties). Git records changes. The [Config Server](../config-server) uses `@EnableConfigServer` to serve those values over HTTP. The service can now load a new setting without rebuilding its JAR.

```mermaid
sequenceDiagram
    participant P as microservice-produits
    participant C as Config Server (9101)
    participant G as GitHub
    P->>C: GET /microservice-produits/default
    C->>G: main
    G-->>C: microservice-produits.properties
    C-->>P: propertySources + version
```

Why keep two lines in the [local file](src/main/resources/application.properties)? Before fetching remote configuration, the client needs its name and the server address.

```properties
spring.application.name=microservice-produits
spring.config.import=configserver:http://localhost:9101
```

In `/microservice-produits/default`, the first part identifies the application. `default` is the profile used here. The Git branch is `main`. The response supplies port `9001`, H2 settings and `mes-configs.limitDeProduits=3`. The import is required. An unavailable server at startup causes the client to fail, which explains the startup order.

**Who defined `mes-configs`?** We did. Spring Boot already understands `server.port`. For our custom key, [ApplicationPropertiesConfiguration](src/main/java/com/mproduits/configurations/ApplicationPropertiesConfiguration.java) pairs the prefix `mes-configs` with the field `limitDeProduits`.

```java
@Component
@ConfigurationProperties(prefix = "mes-configs")
@Getter
@Setter
public class ApplicationPropertiesConfiguration {
    private int limitDeProduits;
}
```

`@Component` lets Spring manage the object, called a *bean*. `@ConfigurationProperties` tells Spring to convert the text `3` into an integer and populate the field. Lombok generates accessors at compile time. Later, `getLimitDeProduits()` reads a value in memory. Each request can run without a GitHub round trip.

### The journey of a product

At startup, Spring Boot calls `run()` on [ServiceProduct](src/main/java/com/mproduits/service/ServiceProduct.java) because it implements `CommandLineRunner`. The method inserts six sample products. The Dell laptop, the mouse and the other four products are recreated each time the in-memory H2 database starts fresh.

[Product](src/main/java/com/mproduits/model/Product.java) maps an object to a row. `@Entity` marks the class for persistence, `@Id` identifies the primary key and `@GeneratedValue` delegates ID generation. The constructor's `0` is the initial value of an `int`. Hibernate assigns the ID during persistence.

Why does [ProductDao](src/main/java/com/mproduits/dao/ProductDao.java) work with an empty body?

```java
public interface ProductDao extends JpaRepository<Product, Integer> {
}
```

`Product` is the entity and `Integer` is its key type. Spring Data JPA creates a runtime implementation for inherited methods such as `findAll()` and `save()`. JPA defines the persistence contract, Hibernate implements it and H2 executes the SQL. In the H2 console, select `jdbc:h2:mem:testdb` and run `SELECT COUNT(*) FROM PRODUCT`. Expect **6**.

### When the browser calls GET /Produits

`@RestController` lets Spring MVC serialize the list as JSON. `@GetMapping` connects the URL to a method. Here are the decisive lines from the [controller](src/main/java/com/mproduits/controller/ProductController.java).

```java
List<Product> products = serviceProduct.findAll();
return products.stream()
        .limit(appProperties.getLimitDeProduits())
        .toList();
```

1. The controller requests products through `IServiceProduct`. `ServiceProduct` delegates to `ProductDao`.
2. `findAll()` loads all six rows. The SQL query has already finished when the Java stream begins.
3. `limit(3)` keeps at most three elements. `toList()` builds the response. No rows are deleted.

**Who calls the constructor?** Spring does. Lombok uses `@RequiredArgsConstructor` to generate a constructor for the `final` fields. Spring supplies the service and configuration. The service receives its repository the same way. In a unit test we can pass a fake service to the controller without starting H2.

**A trick question.** If the list is capped at three, can we request `/Produits/6`? Yes, if that ID exists. This endpoint follows a separate path. `@PathVariable` extracts the ID and `findById` returns an `Optional<Product>`. When empty, `orElseThrow` creates a [ProductNotFoundException](src/main/java/com/mproduits/exceptions/ProductNotFoundException.java). `@ResponseStatus` sets HTTP 404. The Whitelabel page is the HTML rendering of the error.

### A two-minute demo

With Java 17, start `ConfigServerApplication`, then `MicroserviceProduitsApplication` in IntelliJ. The [pom.xml](pom.xml) selects Spring Boot 4.2.0 and imports Spring Cloud 2026.0.0 dependency management. The Config Client starter enables the remote import. If IntelliJ highlights every Spring import, compare with `./mvnw test` before editing code.

```sh
curl -sS http://localhost:9101/microservice-produits/default
curl -sS http://localhost:9001/Produits
curl -sS http://localhost:9001/Produits/1
curl -i http://localhost:9001/Produits/2000
curl -sS http://localhost:9001/actuator/health
```

In the lab 2.1 verification run, the server reported `3`, the list contained three items, ID 1 returned `Laptop`, ID 2000 returned `404`, and Actuator reported `UP`. To investigate a mismatch, inspect `propertySources` and `version` in the first response. Compare that Git revision with the client's startup log entry `Located environment`.

The two Maven tests cover context startup and [persistence](src/test/java/com/mproduits/ProductPersistenceTests.java). In the latter, `flush()` sends SQL writes and `clear()` detaches the objects. Reading the product back then checks more than an in-memory reference. The HTTP checks above are manual. A useful next test would assert the JSON array size and the 404 status.

### In an interview, lead with the decision

> I built a product API with Spring Boot and Spring Data JPA. I wanted to change the list size without rebuilding the application, so I moved the setting into Git and used Spring Cloud Config to serve it at startup. I verified the result by comparing six H2 rows with three products in the response. The main trade-off is a dependency on Config Server during startup. My next step is to refresh that value while the service is running.

**What about a million rows?** `findAll()` would load a million objects to return three. I would ask the repository for a page ordered by ID using `PageRequest.of(0, limit, Sort.by("id"))`. I would first validate a positive, bounded limit. Without explicit sorting, result order is undefined.

**Did you build a full CRUD API?** The service has write methods. The controller exposes two read endpoints. A full CRUD API would also need tested endpoints for creating, updating and deleting products.

**What would you change in production?** I would use a persistent database, restrict the six inserts to a demo profile and use `BigDecimal` for prices. With persistent storage, repeated startup inserts could otherwise create duplicates. Secrets would stay outside the public repository.

### Lab 2.2 · The server says four, the client says three

Keep both applications running. In the configuration repository, change the limit from `3` to `4` on `main`. Repeat the first two demo commands. Wait until the first response shows `4`. How many products appear in the second?

Expect the client to keep returning three. It loaded its settings at startup. A Git commit does not trigger a refresh in this client. In the next lab we will expose `health,refresh` locally, explore `@RefreshScope` and test `POST /actuator/refresh`. The proof will be a four-product list without restarting. Actuator is already a service dependency.

**Try it without notes.** Sketch the two paths and explain when the number 3 crosses the network and when it trims the list.
