#!/bin/sh

cd myapp
mvn clean package
cd ..

docker compose -f docker-compose.yml -f docker-compose.tcp.yml down
docker compose -f docker-compose.yml -f docker-compose.tcp.yml build
docker compose -f docker-compose.yml -f docker-compose.tcp.yml up