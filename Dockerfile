FROM openjdk:21-jdk-slim
ARG JAR_FILE=target/restaurat_reservation_api_chile-0.0.1.jar
COPY ${JAR_FILE} restaurat_reservation_api_chile.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","restaurat_reservation_api_chile.jar"]