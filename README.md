# Selenium Automation Exercise

## Overview
End-to-end automation framework for [Automation Exercise](https://automationexercise.com) using Selenium, TestNG, and ExtentReports.  
It automates user registration, login, product selection, cart checkout, and payment.

---

## Features
- Page Object Model (POM) with (chainable page methods)
- Retry mechanism for failed tests
- Screenshots on test failure
- ExtentReports for reporting
- Popup handling for saved addresses/cards
- Scroll-into-view before clicking elements
- Cross-browser support (Chrome, Firefox, Edge)

---

## Project Structure
src/
├─ main/java/automationExercise/base # BasePage, BaseTest, DriverFactory

├─ main/java/automationExercise/pages # Page classes

├─ main/java/automationExercise/utils # WaitUtils

├─ test/java/automationExercise/tests # Test classes

└─ test/java/automationExercise/listeners # TestListener, RetryAnalyzer
pom.xml
testng.xml


---

## Setup
1. Clone repo:  
```bash

git clone <repo-url>

cd selenium-automation-exercise

## Install dependencies:
mvn clean install

## Run tests using TestNG:
mvn test

Browser can be configured in testng.xml using <parameter name="browser" value="chrome"/>.