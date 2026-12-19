# Java Calculator with GitHub Actions CI/CD

[![Java CI](https://github.com/atharva134kadam/javaCalc/actions/workflows/java-ci.yml/badge.svg)](https://github.com/atharva134kadam/javaCalc/actions/workflows/java-ci.yml)

A hands-on Java calculator project demonstrating Maven, JUnit 5, Git, GitHub, and GitHub Actions CI/CD.

## Features

- Five operations: addition, subtraction, multiplication, division, modulus
- Safe zero handling — division/modulus by zero throw `ArithmeticException`
- JUnit 5 unit tests covering all operations and zero guards
- GitHub Actions CI that compiles, tests, and archives the JAR on every push

## Project structure

```
src/main/java/com/chatura/calculator/
  Calculator.java   # business logic
  Main.java         # entry point
src/test/java/com/chatura/calculator/
  CalculatorTest.java   # JUnit 5 tests
.github/workflows/
  java-ci.yml       # GitHub Actions CI/CD pipeline
pom.xml             # Maven build configuration
```

## Build and test locally

```bash
# Compile
mvn compile

# Run tests
mvn test

# Package into a JAR
mvn package

# Run the application
java -cp target/classes com.chatura.calculator.Main
```

Expected output:

```
JAVA CALCULATOR
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2.0
Modulus: 1
```

## CI/CD

Pushes and pull requests to `main` trigger the `Java CI` workflow, which:

1. Checks out the repository
2. Installs JDK 21 (Temurin) with Maven dependency caching
3. Runs `mvn -B test` to compile and execute JUnit tests
4. Runs `mvn -B package` to build the JAR
5. Uploads the JAR as a workflow artifact for download

View runs under the **Actions** tab of the repository.

## Next steps

- Add an interactive console loop using `Scanner`
- Measure code coverage with JaCoCo
- Extend `java-ci.yml` to publish releases automatically
# javaCalc
