@echo off
cd myapp
call mvn clean package
cd ..

call docker compose down
call docker compose build
call docker compose up