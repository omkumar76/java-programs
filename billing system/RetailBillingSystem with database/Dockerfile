FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src/ src/

COPY lib/ lib/

RUN mkdir -p bin

RUN javac -cp "lib/*" -d bin src/*.java

CMD ["java", "-cp", "bin:lib/*", "Main"]