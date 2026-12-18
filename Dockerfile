FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -Dmaven.test.skip=true dependency:copy-dependencies -DincludeScope=runtime -DoutputDirectory=target/lib

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/Battleship-1.0-SNAPSHOT.jar app.jar
COPY --from=build /app/target/lib ./lib
ENTRYPOINT ["java", "-cp", "app.jar:lib/*", "iscteiul.ista.App"]
