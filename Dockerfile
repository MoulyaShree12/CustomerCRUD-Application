FROM openjdk:23-jdk-slim
EXPOSE 8085
ADD target/springboot-customer-jar.jar springboot-customer-jar.jar
ENTRYPOINT ["java","-jar","/springboot-customer-jar.jar"]