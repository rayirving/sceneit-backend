
# Build the app
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app

# Copy Maven Wrapper and pom
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# Copy source code
COPY src src
# Build JAR
RUN ./mvnw package -DskipTests -B

# Run the app
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]