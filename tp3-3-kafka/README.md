# TP 3.3 : Kafka

Une commande envoyée à une API REST est publiée dans Kafka, puis traitée par deux consommateurs « stock » (même groupe) et un consommateur « mail » (autre groupe).

## Lancer

Prérequis : JDK 17 et Docker.

```bash
docker compose up -d      # Zookeeper et Kafka (localhost:9092)
./mvnw spring-boot:run
docker compose down       # à la fin
```

## Tester

1. Envoyer plusieurs commandes :
   ```bash
   curl -X POST http://localhost:8081/commandes -H 'Content-Type: application/json' -d '{"id":"1","produit":"PC Portable","quantite":10}'
   ```
2. Chaque commande arrive à **un seul** des deux consommateurs stock et **toujours** au consommateur mail.
3. `docker exec tp-kafka kafka-consumer-groups --bootstrap-server localhost:9092 --describe --all-groups` montre la répartition des partitions.

Résultats enregistrés :

- [`console.txt`](screens/console.txt) : sortie console
- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- `JacksonJsonSerializer` / `JacksonJsonDeserializer` remplacent les classes dépréciées.
- Les packages de confiance sont limités à celui du modèle.
- Pas d'option `--enable-preview`. Le test automatique utilise un Kafka embarqué.
- Le document porte le titre « TP N°4 », mais son fichier est le TP 3 du chapitre 3.
