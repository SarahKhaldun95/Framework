# TN: Selenium + TestNG + Allure

Login tests for [Swag Labs](https://www.saucedemo.com/).

Needs Java 17+, Maven and Chrome.

## Run with Maven

Run these from the `TN` folder.

```bash
mvn clean test                              # runs testng.xml
mvn clean test -DsuiteXmlFile=testng.xml    # same, with the XML file named
```

To run another XML file, pass its name with `-DsuiteXmlFile=`.

## Run from the XML file

In IntelliJ, right-click `testng.xml` and choose Run.

## Allure report

Run the tests first, then open the report in the browser:

```bash
mvn clean test
mvn allure:serve
```

To save the report as a folder instead of opening it:

```bash
mvn allure:report
```

The report is saved to `target/site/allure-maven-plugin/index.html`.

Every test gets a screenshot in the report, on pass and on failure. Open a test and look under Tear down.

## Project structure

```
src/main/java/
  pages/LoginPage.java                  login page actions, with @Step for Allure

src/test/java/
  base/BaseTest.java                    opens Chrome before each test, closes it after
  listeners/ScreenshortListener.java    prints START / PASS / FAIL, saves failure screenshots
  tests/LoginTest.java                  valid login and bad logins (DataProvider)

src/test/resources/allure.properties    Allure results go to target/allure-results
testng.xml                              the suite: listener + LoginTest
```

Failure screenshots are also saved to `target/screenshots`.
