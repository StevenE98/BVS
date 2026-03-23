FROM eclipse-temurin:17-jre-alpine
WORKDIR /myapp
COPY target/myapp.jar myapp.jar
EXPOSE 8080/udp
ENTRYPOINT ["java", "-jar", "myapp.jar"]