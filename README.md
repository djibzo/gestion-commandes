# gestion-commandes

API REST pour gérer les clients, les produits, les commandes et les lignes de commande.

Java 21, Spring Boot, préfixe `/api/v1`. La base H2 est enregistrée dans le dossier `data`.

## Lancer

Prérequis : JDK 21 et Maven.

```powershell
mvn spring-boot:run
```

L'application écoute sur http://localhost:8080.

```powershell
mvn test
```

## Endpoints

| Action | Clients | Produits | Commandes | Lignes |
| --- | --- | --- | --- | --- |
| Lister | GET /api/v1/clients | GET /api/v1/products | GET /api/v1/orders | GET /api/v1/order-details |
| Lire | GET /api/v1/clients/{id} | GET /api/v1/products/{id} | GET /api/v1/orders/{id} | GET /api/v1/order-details/{id} |
| Ajouter | POST /api/v1/clients | POST /api/v1/products | POST /api/v1/orders | POST /api/v1/order-details |
| Modifier | PUT /api/v1/clients/{id} | PUT /api/v1/products/{id} | PUT /api/v1/orders/{id} | PUT /api/v1/order-details/{id} |
| Supprimer | DELETE /api/v1/clients/{id} | DELETE /api/v1/products/{id} | DELETE /api/v1/orders/{id} | DELETE /api/v1/order-details/{id} |

Filtres : `GET /api/v1/orders?clientId=1` et `GET /api/v1/order-details?orderId=1`.

`quantity` et `totalPrice` d'une commande sont recalculés à partir de ses lignes. Si `prix` est absent sur une ligne, le prix du produit est utilisé.

Un client qui a des commandes, ou un produit présent sur une ligne, ne peut pas être supprimé.

## Exemples de corps

Client :

```json
{
  "firstname": "Djibril",
  "lastname": "Fall",
  "email": "djibril.fall1@unchk.edu.sn"
}
```

Produit :

```json
{
  "name": "Clavier",
  "price": 25.50
}
```

Commande :

```json
{
  "date": "2026-12-06",
  "clientId": 1
}
```

Ligne :

```json
{
  "orderId": 1,
  "productId": 1,
  "quantite": 2
}
```

## Organisation

Les appels passent par le controller, le service, le DAO, puis le repository.
