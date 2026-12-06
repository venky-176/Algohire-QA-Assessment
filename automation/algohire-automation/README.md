# Algohire QA Automation

## 1. Project Overview

This project contains the UI automation tests developed as part of the **Algohire Technologies QA Engineer Assessment**.

The automation framework uses Selenium WebDriver with Java and TestNG to validate selected functionalities of the web application.

**Application Under Test:** https://automationintesting.online/

### Automation Scope

The following scenarios are included:

1. Admin Login – Verify that login with invalid credentials displays the appropriate error message.
2. Contact Form – Validate contact form submission using valid input data.

Booking functionality is outside the scope of this automation implementation.

## 2. Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | 21 |
| Selenium WebDriver | 4.27.0 |
| TestNG | 7.10.2 |
| Maven | Build and dependency management |
| IntelliJ IDEA | Development environment |
| Google Chrome | Browser under test |

## 3. Framework Design

The project follows the **Page Object Model (POM)** design pattern.

Page classes contain web element locators and methods for interacting with the application. Test classes contain test scenarios and assertions.

This separation improves code organization, maintainability, and reusability.

## 4. Project Structure

```text
algohire-automation/
│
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

### Package Description

- **base:** Contains the BaseTest class responsible for WebDriver initialization and cleanup.
- **pages:** Contains page classes, element locators, and reusable interaction methods.
- **tests:** Contains TestNG test cases and assertions.
- **resources:** Contains the TestNG suite configuration.
- **pom.xml:** Defines project dependencies and Maven build configuration.

## 5. Prerequisites

Before executing the automation tests, ensure that the following are installed:

- Java Development Kit (JDK) 21
- Apache Maven
- Google Chrome browser
- IntelliJ IDEA or another Java IDE

Verify Java and Maven installations:

```bash
java -version
mvn -version
```

Selenium Manager is used through Selenium WebDriver to manage the browser driver.

## 6. Test Scenarios

### 6.1 Admin Invalid Login

**Objective:** Verify that the application rejects invalid admin login credentials.

**Test Steps:**

1. Launch the application.
2. Navigate to the Admin Login page.
3. Enter an invalid username.
4. Enter an invalid password.
5. Click the Login button.
6. Verify that the invalid credentials message is displayed.

**Expected Result:**

The application should display:

```text
Invalid credentials
```

### 6.2 Contact Form Submission

**Objective:** Verify the contact form submission functionality using valid input data.

**Test Steps:**

1. Launch the application.
2. Navigate to the contact form.
3. Enter a valid name.
4. Enter a valid email address.
5. Enter a valid phone number.
6. Enter a valid subject.
7. Enter a valid message.
8. Submit the form.
9. Verify the success confirmation message.

**Contact Form Validation Requirements:**

| Field | Validation |
|---|---|
| Name | Cannot be blank |
| Email | Cannot be blank |
| Phone | Required; 11–21 characters |
| Subject | Required; 5–100 characters |
| Message | Required; 20–2000 characters |

**Expected Result:**

The application should display a confirmation message beginning with:

```text
Thanks for getting in touch
```

## 7. Test Execution

### Using IntelliJ IDEA

1. Open the `algohire-automation` project.
2. Allow Maven to download and resolve dependencies.
3. Navigate to `src/test/resources/testng.xml`.
4. Right-click the file.
5. Select **Run '...testng.xml'**.
6. Review the execution results in the TestNG runner.

### Using Maven

If the TestNG suite is configured in the Maven Surefire plugin, execute:

```bash
mvn clean test
```

## 8. Test Results

The current implementation and execution status are:

| Test Scenario | Status |
|---|---|
| Admin invalid login | Passed |
| Contact form submission | Pending – click-interception issue under investigation |

The contact form's success response has been observed manually in the application. However, the automated submission test is not yet passing.

Test results will be updated after the remaining automation issue is resolved and the tests are executed again.

## 9. Future Improvements

- Complete contact form submission automation.
- Add positive and negative contact form validation scenarios.
- Implement data-driven testing using TestNG.
- Add screenshot capture for failed test cases.
- Generate automated execution reports.
- Integrate the test suite with a CI/CD pipeline.

## 10. Author

**Algohire Technologies – QA Engineer Assessment**

This automation project demonstrates the use of Java, Selenium WebDriver, TestNG, Maven, and the Page Object Model for UI testing.