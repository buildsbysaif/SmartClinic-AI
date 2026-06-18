# ==========================================
# STAGE 1: BUILD STAGE
# ==========================================
# Use an official Maven image with Java 21 to compile the code
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the pom.xml and source code into the container
COPY pom.xml .
COPY src ./src

# Run Maven to build the application (skipping tests to speed up the build)
RUN mvn clean package -DskipTests

# ==========================================
# STAGE 2: RUNTIME STAGE
# ==========================================
# Use a lightweight Java 21 JRE (Java Runtime Environment) to run the app
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy ONLY the compiled .jar file from the Build Stage (discarding Maven and source files)
COPY --from=build /app/target/*.jar app.jar

# Expose port 8080 so the outside world can communicate with it
EXPOSE 8080

# Execute the application
ENTRYPOINT ["java", "-jar", "app.jar"]