# OrangeHRM Automation – Selenium + TestNG + POM

Automated UI tests for the [OrangeHRM open-source demo](https://opensource-demo.orangehrmlive.com/web/index.php/auth/login) (login: `Admin` / `admin123`).

## Stack
Java 17 · Maven · Selenium 4 · TestNG · Allure · Gson

## Structure
```
src/test/java/com/orangehrm
├── base        DriverFactory (ThreadLocal<WebDriver>), BaseTest
├── pages       Page Object Model (BasePage, LoginPage, DashboardPage, EmployeeListPage, ...)
├── tests       LoginTests (TC1-3), PimTests (TC4-8), AdminTests (TC9), UiTests (TC10-11)
└── utils       ConfigReader (java.util.Properties), JsonDataReader (Gson)
src/test/resources
├── config.properties   base.url, browser, explicit.wait
└── testdata.json       data for the TestNG DataProviders
testng.xml              parallel="tests", thread-count="3"
```

## Run
```bash
mvn clean test
```

## Allure report
```bash
mvn test
allure generate allure-results --clean -o allure-report
allure open allure-report
```
Commit and push the generated `allure-report/` folder. `allure-results/` is in `.gitignore` and must not be committed.

## Notes
- The demo site is shared and reset regularly. TC04 searches for the name in `testdata.json` (`knownEmployee`); if that employee no longer exists, change it there.

## Submit
```bash
git init
git add .
git commit -m "OrangeHRM Selenium TestNG automation project"
git branch -M main
git remote add origin https://github.com/<your-username>/automation-testing-graduation-project.git
git push -u origin main
```
The repository must be named `automation-testing-graduation-project` and be Public.
