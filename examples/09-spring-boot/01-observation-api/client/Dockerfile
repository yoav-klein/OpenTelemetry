
FROM gradle:8.14-jdk21 AS builder

WORKDIR /app

COPY . .

RUN gradle bootJar

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=builder /app/app/build/libs/app.jar .

CMD java -jar app.jar
