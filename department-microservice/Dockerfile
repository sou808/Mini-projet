FROM eclipse-temurin:21-jdk

LABEL "org.opencontainers.image.authors"="souha15.com"

COPY target/department-microservice-0.0.1-SNAPSHOT.jar /app/department-microservice.jar

WORKDIR /app
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "department-microservice.jar"]