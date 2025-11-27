FROM eclipse-temurin:21-jdk

LABEL "org.opencontainers.image.authors"="souha15.com"

WORKDIR /app
COPY target/gatewayserver-0.0.1-SNAPSHOT.jar /app/gatewayserver-0.0.1-SNAPSHOT.jar

EXPOSE 8888

ENTRYPOINT ["java", "-jar", "gatewayserver-0.0.1-SNAPSHOT.jar"]
