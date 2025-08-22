# =========================
# Build stage
# =========================
FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -e -DskipTests package

# =========================
# Runtime stage (Tomcat)
# =========================
FROM tomcat:10.1.29-jdk21-temurin
# Remove default webapps
RUN rm -rf /usr/local/tomcat/webapps/*
# Copy WAR as ROOT.war
COPY --from=build /app/target/enigma-spring-war-*.war /usr/local/tomcat/webapps/ROOT.war
# Railway exposes $PORT; Tomcat listens on 8080 but Railway maps it automatically in Docker
ENV JAVA_OPTS=""
CMD ["catalina.sh", "run"]
