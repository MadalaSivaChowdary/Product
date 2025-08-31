FROM openjdk:17-jdk-alpine
EXPOSE 8081
COPY target/product-service.jar product-service.jar
ENTRYPOINT ["java","-jar","product-service.jar","--spring.profiles.active=docker"]