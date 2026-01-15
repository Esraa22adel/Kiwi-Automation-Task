# Kiwi Platform Automation Task

This project automates the Registration and Login flows for the Kiwi Staging environment.

## Tools Used
* **Java** (JDK 25)
* **Selenium WebDriver**
* **TestNG** (Testing Framework)
* **Maven** (Dependency Management)

## Scenarios Automated
1. **Full Registration:** Handles phone/email input, terms acceptance, and OTP bypass.
2. **Successful Login:** Validates login with OTP.
3. **Invalid Login:** Checks error message for short phone numbers.

## How to Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Right-click on `testng.xml` and select **Run**.

## Note on OTP
For the staging environment, the OTP is hardcoded as `9999`.