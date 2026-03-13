FROM eclipse-temurin:17-jdk-alpine
WORKDIR /laba
COPY target/classes /laba/classes
COPY lib /laba/lib
COPY FileForLab5.xml /laba/FileForLab5.xml
COPY src/main/resources/logging.properties /laba/logging.properties
CMD ["java", "-Djava.util.logging.config.file=/laba/logging.properties", "-cp", "/laba/classes:/laba/lib/*", "com.example.Server.Server"]