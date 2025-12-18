# Selenium POM Framework (Beginner Friendly)

This project is a simple Selenium automation framework built using Page Object Model (POM).
It is written from a beginner perspective and is easy to understand, run, and extend.

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven

## Project Structure
selenium-project
│
├── src
│   ├── main
│   │   └── java
│   │       └── pages
│   │           ├── BasePage.java
│   │           └── LoginPage.java
│   │
│   └── test
│       └── java
│           ├── tests
│           │   ├── BaseTest.java
│           │   └── LoginTest.java
│           └── utils
│               └── DriverFactory.java
│
├── pom.xml
├── testng.xml
└── README.md


## How to Run
mvn clean test

## Notes
All test cases are implemented and passing.
Framework is intentionally kept simple for learning and interview use.

