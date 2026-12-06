# Algohire Technologies – QA Engineer Assessment

## 1. Project Overview

This repository contains the work completed as part of the **Algohire Technologies QA Engineer Assessment**.

The objective of this assessment is to evaluate the application from a Quality Assurance perspective through product analysis, exploratory testing, test case design, API testing, database validation, bug reporting, test strategy preparation, and UI automation.

### Application Under Test

| Detail | Information |
|---|---|
| Application | Shady Meadows B&B |
| Application URL | https://automationintesting.online/ |
| Testing Type | Manual and Automation Testing |
| Automation Framework | Selenium WebDriver with Java and TestNG |
| API Testing Tool | Postman |
| Database Testing | SQL |
| IDE | IntelliJ IDEA |

## 2. Tools and Technologies

The following tools and technologies were used during the assessment:

| Tool / Technology | Purpose |
|---|---|
| Java 21 | Automation programming language |
| Selenium WebDriver 4.27.0 | Browser automation |
| TestNG 7.10.2 | Test execution and assertions |
| Maven | Dependency and build management |
| IntelliJ IDEA | Java development environment |
| Google Chrome | Browser under test |
| Postman | API testing and request chaining |
| SQL | Database validation and data analysis |
| PostgreSQL | Database testing exercises |
| Git and GitHub | Version control and project management |
| Browser Developer Tools | Exploratory testing and inspection |

## 3. Assessment Tasks

### Part 1 – Product Understanding

The application was explored to understand its purpose, features, workflows, and major functional areas.

The analysis focused on understanding the user-facing functionality and the administrative interface.

Key areas explored included:

- Application navigation and page structure.
- Room and accommodation information.
- Booking-related functionality.
- Contact form functionality.
- Administrative login and management interface.
- General user interactions and application behavior.

The objective was to establish an understanding of the application before designing test scenarios.

### Part 2 – Exploratory Testing

Exploratory testing was conducted through three structured testing sessions.

| Session | Duration | Focus Area |
|---|---:|---|
| Session 1 | 45 minutes | Application UI and user workflows |
| Session 2 | 45 minutes | Browser Developer Tools and API behavior |
| Session 3 | 50 minutes | Administrative interface and application functionality |
| **Total** | **140 minutes** | |

The testing activities included:

- Exploring application navigation and functionality.
- Inspecting page elements using browser Developer Tools.
- Observing application behavior during user interactions.
- Examining API requests and responses.
- Identifying potential functional issues.
- Capturing screenshots and supporting evidence.

Findings and observations from these sessions were documented as part of the assessment.

### Part 3 – Test Case Design

A structured test case suite was prepared to validate the application's functionality.

The test cases cover positive, negative, boundary, and validation scenarios.

The test case documentation includes:

- Test Case ID.
- Test Scenario.
- Preconditions.
- Test Steps.
- Test Data.
- Expected Result.
- Actual Result.
- Execution Status.
- Priority.

A total of **35 test cases** were prepared.

Eight test cases were identified as suitable candidates for automation.

**Deliverable:** `test-cases/` directory.

### Part 4 – API Testing

API testing was performed using Postman against the Restful Booker API.

**API Base URL:** https://restful-booker.herokuapp.com

**API Documentation:** https://restful-booker.herokuapp.com/apidoc/index.html

The testing activities included:

- Sending HTTP requests using Postman.
- Validating HTTP response status codes.
- Verifying response bodies and data.
- Testing request and response behavior.
- Using environment variables.
- Implementing request chaining.
- Validating data returned from API requests.

A collection containing **15 API requests** was prepared.

A chained workflow consisting of **7 requests** was also implemented to demonstrate the execution of dependent API operations.

API execution evidence was captured and organized for assessment documentation.

**Deliverable:** `api/` directory containing the Postman collection and related files.

### Part 5 – Database Testing

Database testing exercises were performed using a synthetic PostgreSQL dataset and schema.

The objective was to validate data consistency, identify potential data quality issues, and demonstrate SQL-based testing techniques.

The activities included:

- Reviewing the database schema.
- Understanding table relationships.
- Writing SQL queries to retrieve and validate records.
- Checking data consistency.
- Identifying potential duplicate records.
- Checking referential integrity.
- Reviewing booking-related data conditions.

Four SQL queries were prepared to demonstrate database validation and data analysis.

**Important:** The database findings are based on the synthetic dataset created for this assessment. They should not be interpreted as confirmed defects in the live application's production database.

**Deliverable:** `sql/queries.sql`.

### Part 6 – Bug Reporting

Potential defects and data-related issues were documented in a structured bug-reporting format.

A total of **eight bug reports** were prepared.

The reported observations covered areas such as:

- API handling of missing required fields.
- Acceptance of empty values.
- Date validation.
- Price validation.
- Differences between UI and API behavior.
- Overlapping booking records in the synthetic dataset.
- Duplicate payment records in the synthetic dataset.
- Orphan booking references in the synthetic dataset.

Each bug report includes relevant information such as:

- Bug ID.
- Bug Title.
- Description.
- Preconditions.
- Steps to Reproduce.
- Expected Result.
- Actual Result.
- Severity.
- Priority.
- Supporting Evidence.

Screenshots and other supporting evidence were captured where applicable.

**Important:** Findings based on the synthetic database are clearly distinguished from application-level observations. They are not presented as verified defects in the live application's database.

### Part 7 – Test Strategy

A test strategy document was prepared to describe the overall testing approach for the application.

The strategy covers:

- Testing objectives.
- Testing scope.
- In-scope and out-of-scope functionality.
- Testing approach.
- Test environment.
- Functional testing.
- Exploratory testing.
- API testing.
- Database testing.
- Automation testing.
- Risks and dependencies.
- Entry and exit criteria.

The strategy provides a structured approach to validating the application's functionality and identifying potential quality risks.

## 4. UI Automation Framework

UI automation was implemented using Java, Selenium WebDriver, TestNG, and Maven.

The framework follows the **Page Object Model (POM)** design pattern to separate page interactions from test logic.

### Automation Scope

The current automation implementation focuses on:

1. Admin invalid login.
2. Contact form submission.

Booking automation is not included in the current scope.

### Automation Project Structure

```text
automation/
└── algohire-automation/
    │
    ├── README.md
    ├── pom.xml
    │
    └── src/
        └── test/
            ├── java/
            │   ├── base/
            │   │   └── BaseTest.java
            │   │
            │   ├── pages/
            │   │   ├── AdminLoginPage.java
            │   │   └── ContactPage.java
            │   │
            │   └── tests/
            │       ├── AdminLoginTest.java
            │       └── ContactFormTest.java
            │
            └── resources/
                └── testng.xml
```

### Framework Components

**BaseTest.java**

Responsible for:

- Initializing the Chrome WebDriver.
- Opening the application.
- Configuring explicit waits.
- Closing the browser after test execution.

**Page Classes**

The page classes contain:

- Web element locators.
- Page interaction methods.
- Reusable methods for interacting with application functionality.

**Test Classes**

The test classes contain:

- Test scenarios.
- Test data.
- TestNG annotations.
- Assertions to validate application behavior.

**testng.xml**

Defines the TestNG test suite and the test classes to be executed.

### Automated Test Scenarios

| Test Scenario | Description | Current Status |
|---|---|---|
| Admin Invalid Login | Verify rejection of invalid login credentials | Passed |
| Contact Form Submission | Submit valid contact details and verify confirmation | Pending – click-interception issue |

The contact form's successful response has been observed manually. However, the automated click interaction still requires debugging, so this test is not reported as passed.

### Running the Automation Tests

**Prerequisites**

- JDK 21.
- Apache Maven.
- Google Chrome.
- IntelliJ IDEA or another Java IDE.

Verify Java and Maven installation:

```bash
java -version
mvn -version
```

**Execute through IntelliJ IDEA**

1. Open the `algohire-automation` project.
2. Allow Maven dependencies to resolve.
3. Navigate to `src/test/resources/testng.xml`.
4. Right-click the file.
5. Select Run.
6. Review the TestNG execution results.

**Execute through Maven**

From the automation project directory:

```bash
mvn clean test
```

## 5. Repository Organization

The repository is organized to keep the assessment deliverables separate and easy to navigate.

```text
Algohire-QA-Assessment/
│
├── README.md
│
├── report/
│   └── report.pdf
│
├── test-cases/
│   └── test-cases.xlsx
│
├── api/
│   ├── collection.json
│   └── environment.json
│
├── sql/
│   └── queries.sql
│
├── evidence/
│   ├── exploratory/
│   ├── api/
│   ├── database/
│   └── bugs/
│
└── automation/
    └── algohire-automation/
        ├── README.md
        ├── pom.xml
        └── src/
```

*Note: The directory structure above describes the intended organization. Keep the paths and filenames aligned with the actual files committed to the repository.*

## 6. Key Deliverables Summary

| Assessment Part | Deliverable |
|---|---|
| Part 1 | Product understanding and application analysis |
| Part 2 | Three exploratory testing sessions and evidence |
| Part 3 | Excel workbook containing 35 test cases |
| Part 4 | Postman collection containing 15 API requests and a 7-request chained workflow |
| Part 5 | PostgreSQL schema, SQL queries, and data audit |
| Part 6 | Eight structured bug reports with supporting evidence |
| Part 7 | Test strategy document |
| UI Automation | Java Selenium TestNG Maven project |

## 7. Current Automation Execution Status

The current automation execution status is:

| Test | Result |
|---|---|
| Admin invalid login | Passed |
| Contact form submission | Pending |
| Booking automation | Not included in scope |

The automation framework has been configured using Selenium WebDriver, Java, TestNG, and Maven.

The contact form test requires further debugging before it can be marked as passed.

## 8. Future Improvements

The following improvements can be considered:

- Complete contact form submission automation.
- Add positive and negative contact form validation tests.
- Expand automation coverage for additional application workflows.
- Implement data-driven testing using TestNG.
- Add automatic screenshot capture for failed tests.
- Generate detailed test execution reports.
- Integrate automation tests into a CI/CD pipeline.
- Improve test coverage and maintainability.

## 9. Conclusion

This assessment demonstrates a structured Quality Assurance approach covering manual testing, exploratory testing, functional test design, API validation, database testing, defect documentation, test strategy preparation, and UI automation.

The project combines manual and automated testing techniques to evaluate application behavior and document potential quality risks.

The automation framework demonstrates the use of Java, Selenium WebDriver, TestNG, Maven, and the Page Object Model design pattern.

---

**Project:** Algohire Technologies – QA Engineer Assessment  
**Role:** QA Engineer  
**Repository:** Algohire QA Assessment