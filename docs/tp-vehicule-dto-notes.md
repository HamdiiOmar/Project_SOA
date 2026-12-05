# TP Vehicule — DTO, MapStruct, Keywords, jointures et validation

## Organisation

| Élément | Fichier |
|---|---|
| DTO détaillé / requête / résumé | `dto/VehiculeResponseDTO`, `dto/VehiculeRequestDTO`, `dto/VehiculeResumeDTO` |
| DTO de J8 | `dto/NbVehiculesAgenceDTO` |
| Mapper MapStruct | `mapper/VehiculeMapper` (implémentation générée : `VehiculeMapperImpl`) |
| Validation des erreurs | `exception/GlobalExceptionHandler#handleValidation` |
| Keywords K1–K10, JPQL J1–J8 | `repository/IVehiculeRepository` |

Adaptation au modèle : l'identifiant de l'entité s'appelle `idVehicule`, d'où
`@Mapping(target = "id", source = "idVehicule")` dans `toDto` et `toResumeDto`,
et `@Mapping(target = "idVehicule", ignore = true)` dans `toEntity`.

## Endpoints (préfixe `/api/vehicules`)

| Besoin | Méthode | URL |
|---|---|---|
| Liste (résumé) | GET | `/` |
| Détail | GET | `/{id}` |
| Création (201) | POST | `/` |
| K1 marque | GET | `/recherche/marque/{marque}` |
| K2 catégorie + statut | GET | `/recherche/categorie/{categorie}/statut/{statut}` |
| K3 tarif entre min et max | GET | `/recherche/tarif/{min}/{max}` |
| K4 modèle contenant | GET | `/recherche/modele/{motCle}` |
| K5 liste de catégories | GET | `/recherche/categories/{categories}` (ex. `CITADINE,SUV`) |
| K6 immatriculation existe | GET | `/recherche/existe/{immatriculation}` |
| K7 nombre par statut | GET | `/recherche/nombre/{statut}` |
| K8 3 moins chers | GET | `/recherche/moins-chers` |
| K9 véhicules d'une agence | GET | `/recherche/agence/{agenceId}` |
| K10 sans agence | GET | `/recherche/sans-agence` |
| J1 ville de l'agence | GET | `/ville/{ville}` |
| J2 équipement donné | GET | `/equipement/{libelle}` |
| J3 au moins N équipements | GET | `/equipements/min/{n}` |
| J4 réservés par un client | GET | `/client/{clientId}` |
| J5 jamais réservés | GET | `/jamais-reserves` |
| J6 en maintenance à une date | GET | `/maintenance/{date}` (aaaa-mm-jj) |
| J8 nombre par agence | GET | `/stats/par-agence` |

J7 (`findByIdAvecEquipements`) n'a pas d'endpoint propre : il remplace `findById` dans le service.

## Réponses aux questions

**Question 1 — Pourquoi `id` et `statut` sont dans la réponse mais pas dans la requête ?**
Ce sont des valeurs décidées par le serveur, pas par le client. L'`id` est généré par la base
(`@GeneratedValue`) : si le client pouvait l'envoyer, il pourrait écraser un véhicule existant.
Le `statut` est une règle de gestion : un nouveau véhicule est toujours `DISPONIBLE`
(`@Mapping(target = "statut", constant = "DISPONIBLE")`), puis il change via les réservations et
les maintenances. Le client doit en revanche les *lire*, donc ils figurent dans la réponse.

**Question 2 — Pourquoi `toDto` doit-il s'exécuter dans la méthode `@Transactional` du service ?**
`toDto` lit `vehicule.getEquipements()`, une collection chargée en mode *lazy*. Elle n'est chargée
que si la session Hibernate est encore ouverte. Dans le service, la transaction est active : la
lecture fonctionne. Dans le contrôleur, la transaction est terminée : sans Open Session In View on
obtiendrait une `LazyInitializationException`, et avec OSIV on déclencherait des requêtes hors
transaction depuis la couche web. Le service renvoie donc un DTO déjà complet, et le contrôleur ne
manipule jamais d'entité.

**Question 3 — Pourquoi les contraintes sont-elles sur le DTO de requête et pas sur l'entité ?**
- Le DTO représente exactement ce que le client envoie : on contrôle l'entrée à la frontière de
  l'API, avant le service et avant la base (réponse 400 claire au lieu d'une erreur SQL).
- Les règles dépendent du cas d'usage : `agenceId` est obligatoire à la création, mais l'entité
  peut exister sans agence (désaffectation de l'Atelier 8). Une contrainte sur l'entité
  s'appliquerait partout.
- L'entité reste centrée sur la persistance ; l'API peut évoluer sans modifier le modèle JPA.

## Comparaison SQL : `findById` vs J7

- `findById` du repository : 1 requête `vehicule` (+ jointure `agence`, relation `@ManyToOne`
  chargée par défaut), puis une 2ᵉ requête sur `vehicule_equipement` quand le mapper lit les
  équipements (*lazy*).
- J7 `LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements` : **une seule requête** avec
  `left join agence`, `left join vehicule_equipement` et `left join equipement`.
