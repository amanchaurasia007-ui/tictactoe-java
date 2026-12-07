FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY src/ ./src/
RUN javac src/*.java
CMD ["java", "-cp", "src", "TicTacToeBackend"]