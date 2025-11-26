ARG CONTAINER_NAME=authForge

FROM eclipse-temurin:17-jdk as builder

ARG CONTAINER_NAME
WORKDIR /app/$CONTAINER_NAME

COPY ./mvnw .
COPY ./.mvn ./.mvn
COPY ./pom.xml /app/pom.xml
COPY ./pom.xml .

RUN ./mvnw dependency:go-offline

COPY ./src ./src

RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jdk

ARG CONTAINER_NAME

WORKDIR /app

RUN mkdir ./logs

ARG TARGET_FOLDER=/app/$CONTAINER_NAME/target
COPY --from=builder $TARGET_FOLDER/*.jar app.jar

ARG PORT_APP=8080
ENV PORT $PORT_APP
EXPOSE $PORT

ENTRYPOINT ["java", "-jar", "app.jar"]