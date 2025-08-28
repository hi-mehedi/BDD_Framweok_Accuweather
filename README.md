# 🌤️ AccuWeather Automation Test Suite

A robust and scalable **Behavior-Driven Development (BDD)** test automation framework built in Java to verify key features of the **AccuWeather** website.

## 🚀 Features Tested

This suite automates the following user scenarios for `accuweather.com`:
*   **📍 Current Location:** Verifies the "Current Location" label appears.
*   **🔍 Search Functionality:** Tests city search and navigation to the weather forecast page.
*   **🕒 Recent Locations:** Ensures recently searched cities are saved and can be re-selected.
*   **🌡️ Temperature Unit Conversion:** Validates switching temperature units between Celsius (°C) and Fahrenheit (°F).

## 🛠️ Tech Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java |
| **BDD Framework** | Cucumber |
| **Browser Automation** | Selenium WebDriver |
| **Page Object Model** | `aquality-selenium` |
| **Assertions** | TestNG |
| **Build Tool** | Maven |
| **Report Generation** | Allure Framework |



## ⚙️ Prerequisites

*   **Java JDK 11+**
*   **Maven 3.6.3+**
*   **Git**

## 📦 Installation & Setup

1.  **Clone the repository:**
    ```bash
    git clone <your-repository-url>
    cd <your-repository-name>
    ```

2.  **Open the project** in your IDE as a Maven project. Dependencies will download automatically.

3.  **Verify the configuration** in `src/main/resources/environment/prod.json`:
    ```json
    { "host": "https://www.accuweather.com" }
    ```

## 🏃‍♂️ How to Run Tests

### 1. Command Line (Terminal)
Run all tests with Maven:
```bash
mvn test
```
## 📊 Generating Allure Reports

Run tests to generate data:
   ```bash
mvn test
```
Generate & view the report:
   ```bash
allure serve target/allure-results
```

