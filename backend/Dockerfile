FROM gradle:jdk25 AS build
LABEL authors="Wkr1p"
WORKDIR /app
COPY . .
RUN gradle bootJar --no-daemon


FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]