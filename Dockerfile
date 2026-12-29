# Étape 1 : Compilation avec Maven et Java 21
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn clean package -DskipTests -B


# Étape 2 : Déploiement avec Tomcat 11
FROM tomcat:11.0-jdk21-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=build /app/target/bibliotheque.war /usr/local/tomcat/webapps/ROOT.war

ENV CATALINA_OPTS="-Xms64m -Xmx256m"

EXPOSE 8080

CMD ["catalina.sh", "run"]