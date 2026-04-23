FROM bellsoft/liberica-runtime-container:jdk-21-musl
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.config.location=optional:classpath:/, optional:/config/", "-jar", "app.jar"]