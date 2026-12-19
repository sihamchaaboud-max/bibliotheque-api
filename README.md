# API REST - Gestion de bibliothèque

Projet de mise en pratique des principes REST (ENSAH), réalisé avec
Java 17, Spring Boot et Maven.

## Fonctionnalités
- Lister, consulter, ajouter, modifier et supprimer des livres
- Réponses en JSON avec les codes de statut HTTP adaptés
- Validation des données (titre et auteur obligatoires)
- Gestion des erreurs (404 livre introuvable, 400 données invalides)

## Architecture
Controller → Service → Repository (stockage en mémoire)

## Endpoints

| Action | Méthode | URL | Code |
|---|---|---|---|
| Lister | GET | /books | 200 |
| Consulter | GET | /books/{id} | 200 / 404 |
| Ajouter | POST | /books | 201 / 400 |
| Modifier | PUT | /books/{id} | 200 / 404 |
| Supprimer | DELETE | /books/{id} | 204 / 404 |

## Lancer le projet
```
mvn spring-boot:run
```
L'API est disponible sur http://localhost:8080/books

## Exemple de livre (JSON)
```json
{
  "titre": "Le Petit Prince",
  "auteur": "Antoine de Saint-Exupéry",
  "anneePublication": 1943
}
```

## Remarque
Les données sont stockées en mémoire : elles disparaissent à l'arrêt du serveur.