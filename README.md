# CRM Automation Maven Project

This Maven-based project is set up to automate CRM functionalities using Selenium, Cucumber, and TestNG, following the Page Object Model (POM) design pattern.

## Project Structure
- **src/test/java/pages**: Contains Page Object Model classes.
- **src/test/java/gluecode**: Contains Step Definitions and Shared class for managing test state and setup/teardown.
- **src/test/java/tests**: Contains Test Runner classes.
- **src/test/resources/features**: Contains Cucumber Feature files.
- **src/test/resources**: Contains configuration files like `config.properties` and `testng.xml`.
- **src/main/java/utils**: Contains utility classes.

## Key Configuration

### pom.xml
- **Selenium Java**: 4.33.0
- **TestNG**: 6.9.8
- **Cucumber Java**: 7.23.0
- **Commons IO**: 2.10.0
- **Java Version**: 18

### Test Runner
- Configured to run Cucumber tests using TestNG.
- Generates HTML and JSON reports.

### TestNG Suite
- Located at `src/test/resources/testng.xml`.

### Maven Profiles
- `run-specific-tests`: For running individual test classes.
- `run-suite-xml`: For running tests using the suite XML file.

## Import Fixes
Ensure the following imports are correctly added:

### File: `ContactManagementSteps.java`
- Incorrect: `import pages.ContactCreationPage;`
- Correct: `import pages.ContactCreationPage;`

### File: `Shared.java`
- Incorrect: `import org.openqa.selenium.chrome.ChromeDriver;`
- Correct: `import org.openqa.selenium.chrome.ChromeDriver;`

## Execution
- Use Maven commands to run tests.

```bash
# Run specific tests
mvn clean test -P run-specific-tests -DtestClasses=tests.TestRunner

# Run using suite XML
mvn clean test -P run-suite-xml -DsuiteXmlFile=src/test/resources/testng.xml
```

Ensure that the `chromedriver`, `geckodriver`, or `edgedriver` binaries are accessible in your PATH or configured in the `config.properties`.