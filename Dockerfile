FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/spring-k8s-app-1.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
