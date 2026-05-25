# 1. Phase de compilation
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY . .

# Compile le projet principal
RUN mvn -ntp clean package -DskipTests

# 2. Phase d'exécution
FROM tomcat:11.0-jdk21-temurin

# Récupère le WAR du projet principal
COPY --from=build /workspace/target/*.war /usr/local/tomcat/webapps/club.war

COPY keystore.p12 /usr/local/tomcat/conf/keystore.p12
COPY server.xml /usr/local/tomcat/conf/server.xml

EXPOSE 8080 8443