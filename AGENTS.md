# AGENTS.md — microservicio-cine (EC01)

## Stack

- **Spring Boot 4.0.6** (parent), **Java 21**, Maven wrapper (`mvnw`/`mvnw.cmd`)
- **MySQL 8+** via `mysql-connector-j` (runtime scope)
- **Spring Data JPA** with `ddl-auto=update` — schema is auto-managed, no migration tooling
- **Lombok** as annotation processor only (barely used — only imports exist, no Lombok annotations on any entity)
- **SpringDoc OpenAPI** 2.8.6 — Swagger UI at `http://localhost:8081/swagger-ui.html`
- **Spring Security** 7.x via `spring-boot-starter-security`
- **JJWT** 0.12.6 (`io.jsonwebtoken:jjwt-api`, `jjwt-impl`, `jjwt-jackson`) for JWT auth
- **spring-data-jdbc 4.1.0-RC1** also on compile classpath alongside JPA

## Commands

```powershell
./mvnw spring-boot:run          # start dev server on port 8081
./mvnw test                     # run all tests
./mvnw clean compile            # compile only
./mvnw clean package -DskipTests  # build jar skipping tests
```

## Architecture

Single-module Maven project at `com.idat.EC01`. No CI/CD, no README.

### Package layout

```
com.idat.EC01
  ├── Ec01Application.java          # @SpringBootApplication entrypoint
  ├── Model/                        # JPA entities
  │   ├── Pelicula.java             # → peliculas
  │   ├── Sala.java                 # → salas
  │   ├── Asiento.java              # → asientos
  │   ├── Categoria.java            # → categorias
  │   ├── Formato.java              # → formatos
  │   └── Usuario.java              # → usuarios (auth)
  ├── Repository/                   # JpaRepository<Entity, Long>
  ├── Services/                     # Interfaces
  │   └── impl/                     # @Repository implementations
  ├── Security/                     # JWT auth components
  │   ├── JwtUtil.java              # Token generation/validation
  │   ├── JwtRequestFilter.java     # OncePerRequestFilter, extracts Bearer token
  │   ├── MyUserDetailsService.java # @Service, loads user from DB
  │   ├── SecurityConfig.java       # SecurityFilterChain, disables CSRF, stateless
  │   └── dto/
  │       ├── AuthRequest.java      # {username, password}
  │       └── AuthResponse.java     # {token}
  └── Controller/                   # @RestController, @RequestMapping
```

### Key relationships

| Entity | FK → | Cardinality |
|--------|------|-------------|
| Pelicula | Categoria | ManyToOne |
| Sala | Formato | ManyToOne |
| Asiento | Sala | ManyToOne |
| Sala → Asiento | (mappedBy) | OneToMany (`@JsonIgnore`) |
| Categoria → Pelicula | (mappedBy) | OneToMany (`@JsonIgnore`) |
| Formato → Sala | (mappedBy) | OneToMany (`@JsonIgnore`) |

Parent-side `OneToMany` collections are annotated `@JsonIgnore` to prevent circular serialization.

### Auth

| Method | Endpoint | Action |
|--------|----------|--------|
| POST | `/auth/login` | Authenticate user → returns `{token: "..."}` |

All other endpoints require `Authorization: Bearer <token>` (stateless JWT). Swagger UI is excluded from auth.

### REST pattern (5 controllers, identical shape)

| Method | Endpoint | Action |
|--------|----------|--------|
| GET | `/{entity}/listar` | List all |
| GET | `/{entity}/{id}` | Get by ID (→ 404) |
| POST | `/{entity}/crear` | Create (→ 201) |
| PUT | `/{entity}/{id}` | Update (→ 200 / throws RuntimeException) |
| DELETE | `/{entity}/{id}` | Delete (→ 200 "eliminado" / 404 "no encontrado") |

Service impls use `@Repository` (not `@Service`). Controllers wire to impl classes directly (`@Autowired PeliculaServiceImpl`, not the interface).

## Quirks & gotchas

- **No DB test configuration** — the only test (`Ec01ApplicationTests`) will fail without a running MySQL at `localhost:3306/cine_catalogo` with user `root` / pass `123456`. Use `@SpringBootTest` slicing or profile-based config to test in isolation.
- **Service impls are `@Repository`** (not `@Service`). This is non-standard but works due to component scanning. Add new service impls with `@Repository` or `@Service` to stay consistent — don't mix.
- **Controllers inject impl classes** rather than interfaces. Unusual but consistent across all 5 controllers. Follow the same pattern if adding new controllers.
- **Lombok is configured** as annotation processor but not used in any entity. `Categoria.java` has dead imports (`lombok.AllArgsConstructor`, `lombok.NoArgsConstructor`) — don't rely on Lombok for new code unless you add the annotations.
- **`spring-boot-starter-webmvc`** (not `spring-boot-starter-web`) — this is the Spring Boot 4 naming. Tests use `spring-boot-starter-webmvc-test`.
- **`spring-data-jdbc 4.1.0-RC1`** is explicitly pulled in alongside JPA. Be aware both are on the classpath.
- **No CI, no lint, no typecheck** — only Maven compile and surefire tests.
- **`uploads/`** directory exists at root with a DB diagram image (`diagrama_bd.png`) — not referenced in code.
- Hibernate `ddl-auto=update` will auto-create/alter tables. Be careful with production-like data. No Flyway/Liquibase.
