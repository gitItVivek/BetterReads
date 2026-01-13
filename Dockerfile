FROM ubuntu:latest
LABEL authors="VivekJain"

# Step 1: Use a lightweight JDK 17 or 21 base image
FROM eclipse-temurin:25-jdk-alpine

# Step 2: Set the working directory
WORKDIR /app

# Step 3: Copy the JAR file (Make sure you ran 'mvn clean install' first!)
COPY target/*.jar app.jar

# Step 4: Set the Timezone fix via JVM arguments
# This kills the "Asia/Calcutta" error for good.
ENV JAVA_OPTS="-Duser.timezone=UTC"

# Step 5: Run the app
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]