FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean install

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/server/target/*.jar server.jar

EXPOSE 8080/tcp
EXPOSE 8081/udp
EXPOSE 8082/tcp

ENTRYPOINT ["java", "-jar", "server.jar"]