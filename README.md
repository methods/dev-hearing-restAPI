# mireportdataviewstore read-only REST API

A simple Spring Boot API designed to connect to the **mireportdataviewstore** database on a developer's local
machine via port forwarding. This API exposes **read-only endpoints**, is intended for developers to query database
state locally and to facilitate **API-based regression testing** for the MI Assembly Area with **Postman test scripts**.

---

## Prerequisites

- Java 21
- Gradle (included vai ./gradlew wrapper)
- Database Access: A connection to the HMCTS mireportdataviewstore PostgreSQL instance (requires port-forwarding/VPN).

---
## Building and deploying the application

### Building the application

The project uses [Gradle](https://gradle.org) as a build tool. It already contains
`./gradlew` wrapper script, so there's no need to install gradle.

To compile the code and run all tests:

```bash
  ./gradlew build
```
Note: If you wish to skip tests for a faster build, use ./gradlew assemble.

### Running the application

To start the API locally:

To run the application
```bash
  ./gradlew bootRun
```

### Verifying the application

In order to test if the application is up, you can call its health endpoint:

```bash
  curl http://localhost:4550/health
```

You should get a response similar to this:

```
  {"status":"UP","diskSpace":{"status":"UP","total":249644974080,"free":137188298752,"threshold":10485760}}
```

### API Documentation & Interaction
This project includes **Swagger UI**, which allows you to view and interact with the endpoints directly from your
browser:
URL: http://localhost:4550/swagger-ui.html


### Local Setup & Configuration
1. Edit `src/test/resources/application-integration.yaml.template` with your local PostgreSQL credentials.
2. Check `application-integration.yaml` is in `.gitignore`.

### Documentation
For information on the architectural decisions made for this project, please refer to the Architecture Decision Records:
[ADR-0001](docs/adr/0001-project-foundation-choice.md)



## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details

