FROM eclipse-temurin:21-jdk

LABEL "org.opencontainers.image.authors"="souha15.com"

WORKDIR /app
COPY target/employee-0.0.1-SNAPSHOT.jar /app/employee-0.0.1-SNAPSHOT.jar

EXPOSE 8888

ENTRYPOINT ["java", "-jar", "employee-0.0.1-SNAPSHOT.jar"]
