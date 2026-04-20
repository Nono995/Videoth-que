# Migration Plan: Reproduce Jukebox_spring_boot-main architecture in Videotheque

## Steps to complete (will update progress after each step):

### [x] Step 1: Update pom.xml ✅ (fixed parse errors)
- Add spring-boot-starter-validation
- Add springdoc-openapi-starter-webmvc-ui (version 2.5.0 for Boot 4)
- Add profiles: dev (H2), prod (Postgresql dep)
- Align build/finalName, properties with Jukebox style
- Remove unused like webmvc-test

### [ ] Step 2: Create common exception handling (copy Jukebox pattern)
- `src/main/java/msi/videotheque/common/AppException.java` (extends RuntimeException)
- `src/main/java/msi/videotheque/common/ExceptionAdvice.java` (@RestControllerAdvice, handle AppException, method not found etc.)

### [x] Step 3: Refactor services to exact Jukebox pattern (Actor done, Film/Category next)
- Create service/impl package
- `ActorServiceImpl.java` (implements ActorService, @Service, @Autowired ActorRepository, methods: findAll(String search), findById(Long), insert(Actor), update(Long, Actor), delete(Long) - adapt ArtistServiceImpl)
- `FilmServiceImpl.java` (similar, search by title?)
- `CategoryServiceImpl.java` (similar)
- Existing *Service remain interfaces

### [x] Step 4: Add/enhance resources (properties, schema.sql, data-h2.sql) ✅
- `application.properties` (spring.profiles.active=@activatedProperties@, server.servlet.contextPath=/api, springdoc paths, banner off, error.include-message=always)
- `application-dev.properties` (H2 config)
- `application-prod.properties` (Postgres placeholders)
- `schema.sql` (CREATE SCHEMA videotheque_schema; tables Actor, Category, Film with FKs matching models)
- `data-h2.sql` (use videotheque_schema; sample inserts for Actor/Category/Film)

### [x] Step 5: Copy advanced Jukebox features (Docker, Postman partial) ✅
- `docker/docker-compose.yml` (Postgres service)
- `docker/data-postgres.sql` (schema inserts for prod)
- `postman/Videotheque.postman_collection.json` (CRUD for /api/actors, /api/films etc.)
- Update README.md if exists

### [ ] Step 6: Minor adjustments
- Add search endpoint to controllers (@GetMapping(\"/search\") calling service.findAll(search))
- Ensure mvnw/mvnw.cmd like Jukebox

### [ ] Step 7: Validation & Tests
- `mvn clean install`
- Run app dev/prod
- Test endpoints, H2, OpenAPI /api-docs, Postman

**Current Progress: 0/7 - Ready to start Step 1 (pom.xml update). Confirm to proceed.**

