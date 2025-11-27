FROM eclipse-temurin:21-jdk

LABEL "org.opencontainers.image.authors"="souha15.com"

# Copier le bon jar généré par Maven
COPY target/eurekaserver-0.0.1-SNAPSHOT.jar app.jar

WORKDIR /app
EXPOSE 8761

ENTRYPOINT ["java", "-jar", "/app.jar"]
