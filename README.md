<div align="center">

# 🥒 Formation Cucumber — BDD Test Automation

**Learning Project — Selenium + Cucumber + TestNG**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://java.com)
[![Selenium](https://img.shields.io/badge/Selenium-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://selenium.dev)
[![Cucumber](https://img.shields.io/badge/Cucumber-23D96C?style=for-the-badge&logo=cucumber&logoColor=white)](https://cucumber.io)
[![TestNG](https://img.shields.io/badge/TestNG-FF6C37?style=for-the-badge&logo=testng&logoColor=white)](https://testng.org)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org)

</div>

---

## 📌 About

This project was built while learning **Cucumber BDD** (Behavior Driven Development) with Selenium WebDriver and TestNG. Tests are written in **Gherkin** (Given/When/Then) and target the demo e-commerce site [automationteststore.com](https://automationteststore.com).

---

## ✅ What Was Tested

- 🔐 **Login** — valid login, invalid login, data-driven login
- 📝 **Registration** — new user account creation
- 🛒 **Add to Cart** — adding products to the shopping cart
- 💳 **Checkout** — completing the purchase flow
- 🚪 **Logout** — user logout flow

---

## 🛠️ Built With

| Tool | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| Cucumber | BDD framework — Gherkin scenarios |
| TestNG | Test runner and assertions |
| Maven | Build and dependency management |
| ChromeDriver | Chrome browser automation |

---

## 📁 Project Structure
src/test/java/
├── Features/               ← Gherkin test scenarios
│   ├── Login.feature
│   ├── LoginInvalide.feature
│   ├── LoginDataDriven.feature
│   ├── Inscription.feature
│   ├── AjouterPanier.feature
│   ├── CheckOut.feature
│   ├── Logout.feature
│   └── Background.feature
├── StepDefinitions/        ← Java step implementations
│   ├── Login.java
│   ├── LoginInvalide.java
│   ├── LoginDataDriven.java
│   ├── Inscription.java
│   ├── AjoutePanier.java
│   ├── CheckOut.java
│   └── LogOut.java
├── TestNG.java             ← TestNG configuration
├── PriorityTestNG.java     ← Test priority setup
└── TestRunner.java         ← Cucumber test runner
---

## 🧪 Example Scenario

```gherkin
Feature: Add to Cart

  Scenario: Add a product to the cart
    Given I am on the automation test store site
    When I click the register button
    And I enter my login name
    And I enter my password
    And I click login
    Then the product is added to the cart
```

---

## ▶️ How to Run

```bash
# Clone the project
git clone https://github.com/Ines-Amami/your-repo-name.git

# Run all tests
mvn test
```

> Make sure **Java JDK 11+**, **Maven**, and **ChromeDriver** are installed.

---

## 📚 What I Learned

- Writing test scenarios in **Gherkin** language
- Implementing **BDD** with Cucumber and Java
- Using **Selenium WebDriver** to automate browser actions
- Applying the **Page Object Model** pattern
- Running tests with **TestNG** and managing priorities
- Data-driven testing with **Cucumber DataTables**

---

## 👩‍💻 Author

**Ines Amami**

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Ines-Amami)
