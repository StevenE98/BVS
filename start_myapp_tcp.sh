#!/bin/sh

cd myapp
mvn clean package
cd ..

docker compose -f docker-compose.yml -f docker-compose.tcp.yaml down
docker compose -f docker-compose.yml -f docker-compose.tcp.yaml build
docker compose -f docker-compose.yml -f docker-compose.tcp.yaml up