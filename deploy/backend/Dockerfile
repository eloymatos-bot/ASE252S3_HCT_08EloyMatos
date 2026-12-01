FROM maven:3.10-eclipse-temurin-25-noble AS build
WORKDIR /build
COPY sources/backend/pom.xml ./
COPY sources/backend/src ./src
RUN mvn -B -q -DskipTests package

FROM eclipse-temurin:25-jre-noble
WORKDIR /app
COPY --from=build /build/target/*.jar app.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
