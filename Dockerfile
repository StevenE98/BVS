FROM eclipse-temurin:17-jre-alpine
WORKDIR /myapp
COPY myapp/target/myapp.jar myapp.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "myapp.jar"]