FROM eclipse-temurin:17 
COPY target/devopsclass.jar devopsclass.jar
CMD ["java","-jar","devopsclass.jar"]