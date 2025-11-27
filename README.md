# Selenium WebDriver Automation Framework (Java)
Features included:
- Maven project
- Page Object Model (POM)
- Cucumber + TestNG integration
- Screenshot capture on test failure
- Log4j2 logging
- ExtentReports reporting
- Jenkinsfile for CI
- GitHub Actions workflow for CI
- Simple DataFactory for test data generation

How to run locally:
1. `mvn clean test`
2. Reports will be created under `target/` and `reports/` folders.

Jenkins:
- Use the provided `Jenkinsfile` for a simple pipeline.

GitHub Actions:
- Workflow placed at `.github/workflows/maven.yml`
