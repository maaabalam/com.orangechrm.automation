# OrangeHRM UI Automation

Selenium WebDriver UI tests for the OrangeHRM demo site. The project uses Java, Maven, TestNG, and a Page Object Model (POM).

## Requirements

- Java 11 or later
- Maven
- Chrome, Firefox, or Microsoft Edge

Selenium Manager can resolve the browser driver when needed.

## Configuration

Update `src/test/resources/config.properties`:

```properties
browser=chrome
username=Admin
password=********
QA.url=https://opensource-demo.orangehrmlive.com/
Test.url=https://opensource-demo.orangehrmlive.com/
Cert.url=https://opensource-demo.orangehrmlive.com/
```

Supported browser values are `chrome`, `firefox`, and `edge`. The environment selects the matching `<environment>.url` entry and defaults to `QA` (`QA.url`) when `-Denvironment` is not provided. Java system properties override values in the properties file; for example:

```shell
mvn test -Dbrowser=firefox -Denvironment=Test
```

You can also override the selected environment URL directly with `-Durl=https://example.com`. Use appropriate credentials for your environment. Do not commit private credentials.

## Run the tests

Run the TestNG suite configured in `src/test/resources/testng.xml`:

```shell
mvn clean test
```

Surefire reports are generated under `target/surefire-reports`. The TestNG listener also generates an Extent Spark HTML report at `target/extent-reports/ExtentReport.html`, including pass, fail, and skipped test outcomes.

GitHub Actions runs this suite on pushes, pull requests, or manually from the Actions tab. The workflow uploads Surefire and Extent Reports as downloadable run artifacts.

The PIM tests create employee records in the configured OrangeHRM environment. Use a test environment and unique employee data as appropriate. The Directory search test expects a seeded employee matching `aniket`.

## Framework layout

```text
src/main/java/com/orangeHRMpage/       Page objects and page actions
src/main/java/com/orangehrm/Driverutility/Base.java
                                        Browser lifecycle and Selenium action wrappers
src/main/java/com/orangehrm/utilities/ Configuration and data utilities
src/test/java/com/freecrm/com/         TestBase and page-specific TestNG tests
src/test/resources/config.properties   Browser, URL, and login configuration
src/test/resources/testng.xml          TestNG suite
```

`TestBase` starts and closes the configured ThreadLocal WebDriver around each test method. Each test explicitly chains its login through the shared helper; `LoginPage` handles site navigation and authentication. Page objects receive the active driver and use `Base` wrappers for Selenium interactions.

Current page-specific end-to-end coverage includes dashboard widgets and navigation, positive and negative Admin user searches, PIM employee creation and lookup, Recruitment required-field validation, Directory employee search, Leave List search, and the Time employee-search form.
