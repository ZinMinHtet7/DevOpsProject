FROM eclipse-temurin:27
LABEL authors="ZinMinHtet7"
COPY ./target/classes/com /tmp/com
WORKDIR /tmp
ENTRYPOINT ["java", "com.test.Main"]