FROM openjdk:17

COPY target/web-test.jar  /usr/app/

WORKDIR /usr/app/

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "web-test.jar"]