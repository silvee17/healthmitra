# Build Stage
FROM maven:3.8.5-openjdk-17 AS build
COPY . .
RUN mvn clean package -DskipTests

# Run Stage
FROM eclipse-temurin:17-jdk-alpine
COPY --from=build /target/healthmitra-0.0.1-SNAPSHOT.jar healthmitra.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","healthmitra.jar"]


