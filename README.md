# UniVote+

Secure University Online Voting System (UniVote+)

## Tech stack
- Java 17
- Spring Boot
- Spring Security
- JPA / Hibernate
- MySQL
- Thymeleaf + Bootstrap for simple frontend

## Setup (local)

1. Install Java 17 and Maven.
2. Create MySQL database `univote` and update `src/main/resources/application.properties` with credentials.
3. Build and run:

```bash
mvn clean package
mvn spring-boot:run
```

Default admin: username `admin`, password `adminpass` (change immediately).

## Notes
- OTP sending is mocked via application logs (replace `SmsService` with Africa's Talking implementation).
- JWT secret in `application.properties` should be overridden with environment variable `UNIVOTE_JWT_SECRET` in production.
## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
