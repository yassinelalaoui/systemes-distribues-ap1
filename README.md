# Micro-service de comptes bancaires — AP1

Réalisé par **Mohammed Yassine Lamhamdi El Alaoui**.

## Stack et lancement

- Java 17, Spring Boot 2.7.3, Maven
- Spring Web, Spring Data JPA, Spring Data REST, H2, Lombok, Spring GraphQL
- Swagger/OpenAPI (`springdoc-openapi-ui`) et ModelMapper

Depuis ce dossier : `mvn spring-boot:run`. Le service écoute sur `http://localhost:8081`.
La base H2 en mémoire est recréée au démarrage; les comptes et clients d'exemple sont insérés automatiquement.

## Étapes réalisées

1. Projet Spring Boot et dépendances du TP, en Java 17 et Spring Boot 2.7.3.
2. Entités JPA `BankAccount` et `Customer`, avec les types de compte et la relation client-comptes montrée dans la partie GraphQL.
3. Repositories Spring Data JPA.
4. Tests DAO H2 pour la persistance, la recherche par identifiant et la recherche par devise.
5. API REST CRUD sous `/api/bank-accounts`; les mises à jour conservent les champs absents du corps de requête.
6. Exemples `curl` ci-dessous pour tester les verbes REST.
7. Swagger UI et document JSON OpenAPI.
8. API générique Spring Data REST sous `/data/bank-accounts`, avec projection `summary`.
9. DTO d'entrée/sortie et mapper ModelMapper.
10. Couche service transactionnelle injectée par constructeur; le contrôleur REST délègue au service.
11. API GraphQL sous `/graphql`: requêtes, mutations CRUD et navigation client-comptes. Le schéma se trouve dans `src/main/resources/graphql/schema.graphqls`.

## Points d'accès

- REST : `GET/POST http://localhost:8081/api/bank-accounts`, `GET/PUT/DELETE http://localhost:8081/api/bank-accounts/{id}`
- Recherche REST : `GET http://localhost:8081/api/bank-accounts/currency/MAD`; endpoint Spring Data REST équivalent : `GET http://localhost:8081/data/bank-accounts/search/findByCurrency?currency=MAD`.
- Swagger : `http://localhost:8081/swagger-ui.html`; spécification : `http://localhost:8081/v3/api-docs`
- Spring Data REST : `http://localhost:8081/data/bank-accounts?projection=summary`
- H2 Console : `http://localhost:8081/h2-console` (JDBC URL `jdbc:h2:mem:bank-db`, utilisateur `sa`, mot de passe vide)
- GraphQL : POST JSON vers `http://localhost:8081/graphql`; le GraphiQL intégré dépend du support de la version Spring Boot.

## Vérification

La compilation et les tests DAO ont réussi : `mvn test` (2 tests, 0 échec). Les essais HTTP locaux ont aussi vérifié les opérations REST CRUD, la mise à jour partielle, OpenAPI/Swagger, la projection et la recherche Spring Data REST, ainsi que les requêtes, mutations, erreurs et relations GraphQL. La page GraphiQL répond en HTTP 200.

Pour reproduire ces vérifications : `mvn test`, puis `mvn spring-boot:run`.

```sh
curl http://localhost:8081/api/bank-accounts
curl -X POST http://localhost:8081/api/bank-accounts -H "Content-Type: application/json" -d '{"balance":5000,"currency":"MAD","type":"SAVING_ACCOUNT"}'
curl -X POST http://localhost:8081/graphql -H "Content-Type: application/json" -d '{"query":"{ accountList { id balance currency type } }"}'
```

Exemple de mutation GraphQL :

```graphql
mutation {
  addAccount(input: {balance: 9000, currency: "MAD", type: SAVING_ACCOUNT}) {
    id balance currency type
  }
}
```
