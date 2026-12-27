# TP 3.2 : JMS avec ActiveMQ externe

Échanger des commandes avec un broker ActiveMQ externe : une queue (un seul consommateur), un topic (tous les abonnés), les nouvelles tentatives et la Dead Letter Queue.

## Lancer

Prérequis : JDK 17 et Docker.

```bash
docker compose up -d      # ActiveMQ ; console : http://localhost:8161/admin (admin / admin)
./mvnw spring-boot:run
docker compose down       # à la fin
```

## Tester

1. `POST http://localhost:8081/api/commandes` : la commande est reçue par un seul consommateur.
2. `POST /api/notifications` : les deux abonnés du topic reçoivent le message.
3. Envoyer la commande `CMD-ERR` : 7 tentatives (1 envoi + 6 relivraisons), puis le message arrive dans `ActiveMQ.DLQ`.
4. Vérifier les files dans la console ActiveMQ.

Résultats enregistrés :

- [`console.txt`](screens/console.txt) : sortie console
- [`tests-api.txt`](screens/tests-api.txt) : commandes `curl` et réponses

## Captures d'écran

**Queues**

![Queues](screens/01-console-queues.png)

**Topics**

![Topics](screens/02-console-topics.png)

**Message en erreur dans la Dead Letter Queue**

![Message en erreur dans la Dead Letter Queue](screens/03-dead-letter-queue.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Le second listener `recevoirCommande(Message)` sur la même queue est retiré : il prenait une partie des messages du premier.
- Le listener du topic utilise une concurrence de 1 pour éviter les doublons.
- ActiveMQ est lancé avec `docker compose` au lieu de `docker run`.
