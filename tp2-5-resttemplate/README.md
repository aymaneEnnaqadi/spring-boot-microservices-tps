# TP 2.5 : RestTemplate

Gérer des employés avec un back-end REST (`resttemplate-back`, H2) et un front-end JSP (`resttemplate-front`) qui l'appelle avec `RestTemplate`.

## Lancer

Prérequis : JDK 17 ou Docker.

```bash
docker compose up -d --build   # front : http://localhost:9191, back : http://localhost:9090
docker compose down            # à la fin
```

Sans Docker : `./mvnw spring-boot:run` dans `resttemplate-back`, puis dans `resttemplate-front`.

## Tester

1. <http://localhost:9191/viewemp> : liste des employés.
2. Ajouter, modifier puis supprimer un employé.
3. Appeler le back-end : `/rest/emp` (JSON ou XML), `/rest/emp/id/1`, `/rest/sort/salaire`, `/rest/pagination/0/2`.

Résultats enregistrés :

- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Liste**

![Liste](screens/01-liste.png)

**Ajout**

![Ajout](screens/02-ajout.png)

**Liste après ajout**

![Liste après ajout](screens/03-apres-ajout.png)

**Modification**

![Modification](screens/04-modification.png)

**Liste après suppression**

![Liste après suppression](screens/05-apres-suppression.png)

## Différences avec le document

- Versions : Spring Boot 3.3.6 et Java 17.
- La modification utilise `PUT` au lieu de `POST`.
- `findById` remplace `getOne`, déprécié.
- Le tri lit la base de données ; la version du document convertissait l'objet `Sort` lui-même.
