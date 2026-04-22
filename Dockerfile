FROM openjdk:17

WORKDIR /app

COPY BusApp.jar BusApp.jar

CMD ["java", "-jar", "BusApp.jar"]