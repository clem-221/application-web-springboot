# Application Web Spring Boot – Gestion d'employés (Thymeleaf)

Deuxième projet réalisé dans le cadre du cours OpenClassrooms **[Créez une application Java avec Spring Boot](https://openclassrooms.com/fr/courses/6900101-creez-une-application-java-avec-spring-boot)**.

Cette application web affiche et gère une liste d'employés depuis une interface HTML (Thymeleaf), en consommant les données via des appels HTTP vers l'[API REST développée dans le premier projet](https://github.com/clem-221/api_springboot). Elle ne contient elle-même aucune base de données : toute la persistance passe par l'API.

## Ce que j'ai appris / mis en pratique

- Créer une application MVC Spring Boot avec un moteur de template **Thymeleaf** (`th:each`, `th:if`, `th:field`, `th:object`, `th:action`)
- Séparer la responsabilité de consommation d'une API externe dans une couche dédiée (**pattern Proxy**), plutôt que d'appeler l'API directement depuis le service
- Utiliser `RestTemplate` pour consommer une API REST (GET, POST, PUT, DELETE) et `ParameterizedTypeReference` pour désérialiser une liste
- Externaliser une configuration avec `@ConfigurationProperties` (URL de l'API définie dans `application.properties`, injectable et modifiable sans toucher au code)
- Gérer un formulaire HTML lié à un objet Java via Thymeleaf, avec création/mise à jour selon la présence d'un id
- Appliquer une règle de gestion côté service (mise en majuscule du nom de famille avant sauvegarde)
- Tester un contrôleur MVC avec `MockMvc` en vérifiant à la fois le statut HTTP, la vue retournée et le contenu du HTML

## Stack technique

- Java 25
- Spring Boot (Spring Web MVC, Thymeleaf)
- RestTemplate (client HTTP vers l'API)
- Lombok
- Maven
- JUnit 5 / MockMvc pour les tests

## Architecture

Cette application ne fait que de l'affichage et de la délégation : elle ne stocke rien elle-même, toutes les données viennent de l'API.

```
Navigateur ⇄ EmployeeController ⇄ EmployeeService ⇄ EmployeeProxy ⇄ API REST (localhost:9000)
                                                                        │
                                                                   Base H2
```

## Structure du projet

```
src/main/java/com/openclassrooms/webapp/
├── WebappApplication.java           # Point d'entrée de l'application
├── model/
│   └── Employee.java                # DTO représentant un employé (miroir du modèle de l'API)
├── configuration/
│   └── CustomProperties.java        # Propriété personnalisée : URL de base de l'API
├── repository/
│   └── EmployeeProxy.java           # Client REST vers l'API (RestTemplate)
├── service/
│   └── EmployeeService.java         # Logique métier (règles de gestion, délégation au proxy)
└── controller/
    └── EmployeeController.java      # Contrôleur MVC (pages et formulaire)

src/main/resources/
├── application.properties           # Configuration (port, URL de l'API, logs)
└── templates/
    └── home.html                    # Vue Thymeleaf : liste des employés + formulaire

src/test/java/com/openclassrooms/webapp/
├── WebappApplicationTests.java      # Test de chargement du contexte Spring
└── EmployeeControllerTest.java      # Test de la page d'accueil (statut, vue, contenu)
```

## Pages et actions disponibles

| Méthode | URL                        | Action                                              |
|---------|----------------------------|------------------------------------------------------|
| GET     | `/`                        | Affiche la liste des employés et le formulaire de création |
| POST    | `/saveEmployee`            | Crée un nouvel employé, ou met à jour s'il a déjà un id |
| GET     | `/deleteEmployee/{id}`     | Supprime un employé puis redirige vers l'accueil     |

## Prérequis

Cette application ne fonctionne pas seule : elle a besoin que l'**API REST** (projet [api_springboot](https://github.com/clem-221/api_springboot)) tourne sur `http://localhost:9000`.

## Lancer le projet

1. Démarrer d'abord l'API :
   ```bash
   cd api_springboot
   ./mvnw spring-boot:run
   ```
2. Puis démarrer l'application web :
   ```bash
   cd webapp
   ./mvnw spring-boot:run
   ```

L'application est ensuite accessible sur **http://localhost:9001**.

## Configuration

L'URL de l'API consommée est définie dans `application.properties` :

```properties
com.openclassrooms.webapp.apiUrl=http://localhost:9000
```

Elle est injectée automatiquement dans `CustomProperties` grâce à `@ConfigurationProperties`, ce qui permet de changer l'URL de l'API sans modifier le code.

## Lancer les tests

```bash
./mvnw test
```

## Pistes d'amélioration

- Gérer les erreurs de communication avec l'API (timeout, API indisponible, 404...) au lieu de laisser une exception remonter
- Remplacer `RestTemplate` (déprécié à terme) par `RestClient` ou `WebClient`
- Ajouter la validation des champs du formulaire côté serveur
- Ajouter un bouton/formulaire de modification d'un employé existant (actuellement seuls la création et la suppression sont exposées dans la vue)

## Ressources

- [Cours OpenClassrooms : Créez une application Java avec Spring Boot](https://openclassrooms.com/fr/courses/6900101-creez-une-application-java-avec-spring-boot)
- [Documentation Spring Boot](https://docs.spring.io/spring-boot/index.html)
- [Documentation Thymeleaf](https://www.thymeleaf.org/documentation.html)
