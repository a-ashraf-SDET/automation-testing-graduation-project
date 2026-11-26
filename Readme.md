# OrangeHRM Automation Testing Graduation Project

A scalable, maintainable, and thread-safe **Test Automation Framework** built from scratch using **Java**, **Selenium WebDriver**, **TestNG**, and **Allure Reports**. Designed around the **Page Object Model (POM)** design pattern to automate end-to-end functional and UI scenarios for the **OrangeHRM** HR Management System.

---
## 📋 Table of Contents
- [Key Framework Features](#-key-framework-features)
- [Tech Stack & Dependencies](#-tech-stack--dependencies)
- [Project Architecture](#-project-architecture)
- [Configuration & Test Data](#-configuration--test-data)
- [Covered Test Cases (11 Scenarios)](#-automated-test-scenarios-11-test-cases)
- [Parallel Execution Strategy](#-parallel-execution-strategy)
- [How to Run & Generate Reports](#-how-to-run--generate-reports)
---
## 🛠 Tech Stack & Architecture
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG (Parallel Execution & DataProvider)
* **Design Pattern:** Page Object Model (POM) with `BasePage` & `BaseTest`
* **Thread Safety:** `ThreadLocal<WebDriver>` to guarantee isolated browser sessions across concurrent threads without race conditions. for parallel test execution 
* **Synchronization:** Explicit Waits (`WebDriverWait` & `ExpectedConditions`) — zero `Thread.sleep()`
* **Data-Driven Testing:** External JSON test data parsed via Jackson (`JsonDataReader`)
* **Configuration Management:** `config.properties` (`ConfigReader`)
* * **Automatic Flaky Test Recovery (Bonus):** Implements TestNG's `IRetryAnalyzer` and `IAnnotationTransformer` (`RetryAnalyzer` & `RetryListener`) to automatically re-run failed tests caused by transient network delays.
* **Reporting:** Allure Reports (`allure-report`)
* **Resilience (Bonus):** Custom `IRetryAnalyzer` & `IAnnotationTransformer` for automatic retry on flaky failures

## 🛠 Tech Stack & Dependencies

| Tool / Library | Purpose |
| :--- | :--- |
| **Java** | Core programming language |
| **Selenium WebDriver** | Browser automation and DOM interaction |
| **TestNG** | Test execution, assertions, `@DataProvider`, and parallel suites |
| **Maven** | Dependency management and build lifecycle (`maven-surefire-plugin`) |
| **Jackson Databind** | Parsing external JSON test data files |
| **Allure Framework** | Generating detailed interactive HTML test reports |
| **Log4j2** | Structured execution logging |

## 📂 Project Architecture
```text
automation-testing-graduation-project
├── src
│   ├── main/java
│   │   ├── pages
│   │   │   ├── BasePage.java            # Reusable Selenium wrappers & Explicit Waits
│   │   │   ├── LoginPage.java           # Login page locators & authentication methods
│   │   │   ├── DashboardPage.java       # Navigation sidebar, header & footer actions
│   │   │   ├── PIMPage.java             # Employee search & Add Employee workflows
│   │   │   └── AdminPage.java           # Admin user management form verifications
│   │   └── utils
│   │       ├── ConfigReader.java        # Reads properties from config.properties
│   │       └── JsonDataReader.java      # Reads test data from testData.json
│   └── test
│       ├── java
│       │   ├── base
│       │   │   ├── BaseTest.java        # ThreadLocal WebDriver lifecycle (@BeforeMethod/@AfterMethod)
│       │   │   ├── RetryAnalyzer.java   # Custom retry logic for failed tests
│       │   │   └── RetryListener.java   # Global annotation transformer for retries
│       │   └── tests
│       │       ├── LoginTests.java      # Authentication test suite (TC #1 - TC #3)
│       │       ├── PIMTests.java        # Employee management test suite (TC #4 - TC #8)
│       │       └── AdminAndUITests.java # Admin & UI verification suite (TC #9 - TC #11)
│       └── resources
│           ├── config
│           │   └── config.properties    # Environment & browser settings
│           └── testdata
│               └── testData.json        # External JSON test data
├── allure-report                        # Pre-generated HTML Allure Report
├── pom.xml                              # Maven configuration, dependencies & plugins
├── testng.xml                           # Parallel execution suite configuration
└── README.md                            # Project documentation
```
---

⚙️ Configuration & Test Data

### 1. Environment Configuration (`src/test/resources/config/config.properties`)
```properties
base.url=https://orangehrmlive.com
browser=chrome
explicit.wait=20
```

### 2. External Test Data (`src/test/resources/testdata/testData.json`)
Stores credentials, search queries, and new employee details cleanly separated from test logic.

---

## ✅ Covered Test Cases (11 Scenarios)
1. **Valid Login:** Verify successful login with valid credentials and redirection to Dashboard.
2. **Invalid Login:** Verify error message `"Invalid credentials"` appears on wrong credentials.
3. **Empty Fields Login:** Verify `"Required"` validation messages appear under both fields.
4. **Search Existing Employee:** Verify searching by employee name returns matching records in PIM.
5. **Search Non-Existing Employee:** Verify `"No Records Found"` is displayed for non-existent employees.
6. **Navigate to Add Employee Page:** Verify Add Employee form loads with First & Last Name fields.
7. **Add Employee - Missing Required Field:** Verify `"Required"` validation error when First Name is omitted.
8. **Add Employee - End-to-End Flow:** Create a new employee, verify Personal Details page, and locate them in Employee List.
9. **Admin - Navigate to Add User Page:** Verify User Role, Employee Name, Username, and Password fields are visible.
10. **Footer Copyright & Link:** Verify `"OrangeHRM, Inc"` text and external link opens in a new browser tab.
11. **Sidebar Menu Verification:** Verify all core modules (`Admin`, `PIM`, `Leave`, `Time`, `Recruitment`, `My Info`, `Performance`, `Dashboard`) are displayed.

---

## ⚡ Parallel Execution Strategy
Configured in `testng.xml` using `parallel="tests"` with `thread-count="2"` (or `3`), running `LoginTests`, `PIMTests`, and `AdminAndUITests` concurrently while `ThreadLocal<WebDriver>` guarantees isolated browser instances per thread.

---

## 🚀 How to Run & Generate Reports

### 1. Clone the Repository
```bash
git clone https://github.com
cd automation-testing-graduation-project
```

### 2. Run Full Test Suite via Maven
```bash
mvn clean test
```

### 3. Generate & View Allure Report
```bash
mvn allure:report
mvn allure:serve
```
*(Alternatively, open `allure-report/index.html` using any local HTTP server).*