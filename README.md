# Java + Spring Boot — a SPARC Cloud template

A web app in Java with **Spring Boot** 4.2: REST endpoints and a built-in server.

```
src/main/java/…/AppApplication.java the Spring Boot app and its routes
pom.xml                             the Java version (25), Spring Boot 4.2 and the dependencies
.mvn/wrapper/maven-wrapper.propertiesthe Maven version, with a checksum
mvnw, mvnw.cmd                      the Maven Wrapper: builds with the pinned Maven
sparc.json                          tells SPARC Cloud how to run this (port, health check)
```

## Run it on your computer

You need Java 25 (JDK) and Maven installed.

```sh
./mvnw spring-boot:run
```

Then open http://localhost:8080 . The health check is http://localhost:8080/healthz .

## Deploy on SPARC Cloud

1. Dashboard → **Templates** → *Java + Spring Boot* → **Create my copy on GitHub**. GitHub opens: choose your account (or
   your startup's organization) and a repository name, then **Create repository**. The copy is yours: change anything.
2. Back in the dashboard: **I've created it** → pick your new repository (press **Refresh** if you don't see it).
3. Check the review screen (port 8080, health check `/healthz`) and press **Create**.
4. SPARC Cloud builds and deploys it. Every push to your repository builds a new version (see the app's
   **Auto-deploy** tab to deploy those automatically).

SPARC Cloud builds it **without a Dockerfile**: it reads the pom.xml project files, installs Java 25 (JDK) and Maven with
Railpack, and runs it on port 8080 as user 1000 (not root). The build has 2 CPU and 4 GiB of memory.

## Change things

- Routes and pages: the file in the table above (`main.go`, `src/main.rs`, …).
- Add a dependency, then commit the lock file it changes (`go.sum`, `Cargo.lock`, `packages.lock.json`, `pom.xml`).
- Keep `/healthz`: without it the health check fails.
- Settings from the dashboard arrive as environment variables.

## Licence

MIT (see `LICENSE`). The copy you made is yours.
