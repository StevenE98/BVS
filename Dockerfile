FROM ubuntu:latest
RUN apt-get update && apt-get install -y python3
COPY . /app
WORKDIR /app
EXPOSE 8080
CMD ["-jar", "myapp.jar"]