FROM maven:3.9.12-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/server.jar server.jar

EXPOSE 10000

ENTRYPOINT ["java", "-Xms128m", "-Xmx256m", "-jar", "server.jar"]
