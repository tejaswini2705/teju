FROM eclipse-temurin:17
COPY target/empapp.jar empapp.jar 
CMD ["java","-jar","empapp.jar"]