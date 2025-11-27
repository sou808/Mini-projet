FROM eclipse-temurin:21-jdk

LABEL "org.opencontainers.image.authors"="souha15.com"

# Copier le bon jar généré par Maven
COPY target/configserver-0.0.1-SNAPSHOT.jar app.jar

WORKDIR /app
EXPOSE 9999

ENTRYPOINT ["java", "-jar", "/app.jar"]
