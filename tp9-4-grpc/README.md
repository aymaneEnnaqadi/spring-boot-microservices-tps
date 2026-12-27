# TP 9.4 : gRPC

Développer un serveur (`tpgrpcserver`) et des clients (`tpgrpcclient`) gRPC pour les 4 modèles : unary, server streaming, client streaming et bidirectionnel.

## Lancer

Prérequis : JDK 17.

```bash
cd tpgrpcserver && ./mvnw clean package
cd ../tpgrpcclient && ./mvnw clean package
```

Dans l'IDE, lancer `GrpcServer` (port 9999), puis un client : `UnaryModelClient`, `ServerStreamingClient`, `ClientStreamingClient` ou `BidirictionnalModelClient`.

## Tester

1. Lancer le serveur, puis chaque client ; comparer avec les sorties enregistrées.
2. Appeler le serveur sans client Java, avec `grpcurl`.

Résultats enregistrés :

- [`1-unary.txt`](screens/1-unary.txt) : unary
- [`2-server-streaming.txt`](screens/2-server-streaming.txt) : server streaming
- [`3-client-streaming.txt`](screens/3-client-streaming.txt) : client streaming
- [`4-bidirectional.txt`](screens/4-bidirectional.txt) : bidirectionnel
- [`tests-grpcurl.txt`](screens/tests-grpcurl.txt) : appels `grpcurl`

## Différences avec le document

- Versions récentes des bibliothèques, Java 17 (projets Maven sans Spring Boot).
- BloomRPC n'est plus maintenu : `grpcurl` (image Docker) le remplace.
- Le code est généré par `protobuf-maven-plugin` (ascopes) depuis `src/main/protobuf` ; il n'est pas versionné.
