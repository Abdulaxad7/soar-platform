FROM eclipse-temurin:17-jdk-jammy AS build

LABEL authors="soliq.service.uz"

WORKDIR /app

COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

COPY src ./src

RUN apt-get update && apt-get install -y dos2unix

RUN dos2unix ./gradlew

RUN chmod +x ./gradlew

RUN ./gradlew bootJar -x test

# Stage 2:
FROM eclipse-temurin:17-jre-jammy AS run

LABEL authors="soliq.service.uz"

WORKDIR /app

COPY --from=build /app/build/libs/*.jar inventory-service.jar

COPY src/main/resources/schema/products.sql products.sql

EXPOSE 8083

ENTRYPOINT ["java", "-jar", "inventory-service.jar"]
