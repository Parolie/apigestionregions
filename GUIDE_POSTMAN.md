# Guide de Test API avec Postman

## Configuration de base

- **URL de base** : `http://localhost:8080`
- **Port** : `8080`
- **Format** : JSON

## Endpoints disponibles

### 1. Lister toutes les régions (avec pays)
- **Méthode** : `GET`
- **URL** : `http://localhost:8080/api/regions`
- **Headers** : Aucun requis
- **Body** : Aucun

**Exemple de réponse** :
```json
[
  {
    "id": 1,
    "codeRegion": "BKO",
    "nom": "Bamako",
    "activiteDominante": "Commerce",
    "superficie": 252.0,
    "population": 2000000,
    "anneePopulation": 2020,
    "langueMajoritaire": "Bambara",
    "pays": {
      "id": 1,
      "nom": "Mali"
    }
  }
]
```

### 2. Lister les régions (simple, sans détails pays)
- **Méthode** : `GET`
- **URL** : `http://localhost:8080/api/regions/simple`
- **Headers** : Aucun requis
- **Body** : Aucun

### 3. Ajouter une région
- **Méthode** : `POST`
- **URL** : `http://localhost:8080/api/regions`
- **Headers** :
  - `Content-Type: application/json`
- **Body** (raw JSON) :
```json
{
  "codeRegion": "BKO",
  "nom": "Bamako",
  "activiteDominante": "Commerce",
  "superficie": 252.0,
  "population": 2000000,
  "anneePopulation": 2020,
  "langueMajoritaire": "Bambara",
  "pays": {
    "id": 1
  }
}
```

**Note** : Le pays doit exister dans la base de données. Par défaut, le pays "Mali" avec l'ID 1 est créé automatiquement au démarrage.

### 4. Modifier une région
- **Méthode** : `PUT`
- **URL** : `http://localhost:8080/api/regions/{id}`
- **Exemple** : `http://localhost:8080/api/regions/1`
- **Headers** :
  - `Content-Type: application/json`
- **Body** (raw JSON) :
```json
{
  "codeRegion": "BKO",
  "nom": "Bamako Capital",
  "activiteDominante": "Commerce et Administration",
  "superficie": 252.0,
  "population": 2100000,
  "anneePopulation": 2021,
  "langueMajoritaire": "Bambara",
  "pays": {
    "id": 1
  }
}
```

### 5. Supprimer une région
- **Méthode** : `DELETE`
- **URL** : `http://localhost:8080/api/regions/{id}`
- **Exemple** : `http://localhost:8080/api/regions/1`
- **Headers** : Aucun requis
- **Body** : Aucun
- **Réponse attendue** : `204 No Content`

## Étapes pour tester dans Postman

1. **Démarrer l'application Spring Boot**
   - Assurez-vous que l'application est démarrée sur le port 8080
   - Vérifiez que MySQL est en cours d'exécution et que la base de données `isimtourist_db` existe

2. **Créer une nouvelle requête dans Postman**
   - Cliquez sur "New" → "HTTP Request"
   - Sélectionnez la méthode HTTP appropriée (GET, POST, PUT, DELETE)
   - Entrez l'URL complète

3. **Pour les requêtes POST et PUT**
   - Allez dans l'onglet "Body"
   - Sélectionnez "raw"
   - Choisissez "JSON" dans le menu déroulant
   - Collez le JSON d'exemple ci-dessus

4. **Envoyer la requête**
   - Cliquez sur "Send"
   - Vérifiez la réponse dans la section inférieure

## Problèmes courants et solutions

### Erreur 500 - Internal Server Error
- Vérifiez que la base de données MySQL est en cours d'exécution
- Vérifiez les logs de l'application Spring Boot pour plus de détails
- Assurez-vous que le pays existe avant de créer une région

### Erreur 404 - Not Found
- Vérifiez que l'application Spring Boot est bien démarrée
- Vérifiez l'URL (doit commencer par `/api/regions`)
- Vérifiez le port (par défaut 8080)

### Erreur de connexion
- Vérifiez que l'application est bien démarrée
- Vérifiez que le port 8080 n'est pas utilisé par un autre processus
- Vérifiez les paramètres de connexion MySQL dans `application.properties`

### Erreur de sérialisation JSON
- Les relations JPA sont maintenant configurées pour fonctionner correctement
- Si vous voyez encore des erreurs, redémarrez l'application

## Exemple de collection Postman

Vous pouvez créer une collection Postman avec ces requêtes :
1. GET - Lister régions
2. GET - Lister régions simple
3. POST - Ajouter région
4. PUT - Modifier région (ID: 1)
5. DELETE - Supprimer région (ID: 1)

