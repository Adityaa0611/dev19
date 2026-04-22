FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY cal.java .
RUN cal.java
CMD ["java", "cal"]