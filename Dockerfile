FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY cal.java .
RUN javac cal.java
CMD ["java", "cal"]