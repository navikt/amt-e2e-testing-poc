FROM gradle:8.14.1-jdk21 AS builder

WORKDIR /app

COPY gradle/ gradle/
COPY gradlew .
COPY gradlew.bat .
COPY settings.gradle.kts .
COPY app/build.gradle.kts app/

COPY app/src/ app/src/

RUN ./gradlew app:shadowJar --no-daemon --parallel --max-workers=4 -Dorg.gradle.jvmargs="-Xmx1024m -Xms256m"

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=builder /app/app/build/libs/app-all.jar app.jar

ENV PORT=8085

EXPOSE 8085

CMD ["java", "-jar", "app.jar"]