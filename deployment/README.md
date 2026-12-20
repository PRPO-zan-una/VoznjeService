# Deployment files

The Dockerfiles use the repository root as the Docker build context.

Build the Quarkus application from the repository root:

```powershell
.\mvnw.cmd -pl voznje-api -am package
```

Build the JVM image:

```powershell
docker build -f deployment/Dockerfile.jvm -t quarkus/voznje-service-jvm .
```

Run it with the original API port:

```powershell
docker run --rm -p 8081:8081 quarkus/voznje-service-jvm
```

The native Dockerfiles require a native build and the appropriate native toolchain/container setup.
