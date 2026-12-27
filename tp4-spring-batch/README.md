# TP 4 : Spring Batch

Importer un fichier CSV de clients dans H2 avec un job Spring Batch, puis calculer des statistiques et générer un rapport PDF.

## Lancer

Prérequis : JDK 17.

```bash
./mvnw spring-boot:run
```

## Tester

1. Au démarrage, le job exécute les étapes import, statistiques et rapport ; la console affiche `COMPLETED`.
2. Ouvrir la console H2, <http://localhost:8080/h2-console> (URL JDBC `jdbc:h2:mem:testdb`, utilisateur `sa`, sans mot de passe) : `SELECT * FROM CLIENTS`.
3. Ouvrir `rapport-clients.pdf`, créé dans le dossier du projet.

Résultats enregistrés :

- [`console.txt`](screens/console.txt) : sortie console
- [`rapport-clients.pdf`](screens/rapport-clients.pdf) : rapport PDF généré

## Captures d'écran

**Clients importés dans H2**

![Clients importés dans H2](screens/h2-clients.png)

**Rapport PDF généré**

![Rapport PDF généré](screens/rapport-clients.png)

## Différences avec le document

- Versions : Spring Boot 4.2.0 et Java 17.
- Pas de `@EnableBatchProcessing`, qui désactive la configuration automatique de Spring Boot.
- L'écriture par lots utilise l'API actuelle `.chunk(5).transactionManager(...)`.
- La faute `importClienStep` est corrigée et le bean d'écriture s'appelle `clientWriter`.
