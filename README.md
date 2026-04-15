Amazon Web Automation Project 🚀
📌 Project Overview
This project is a comprehensive automation framework built using Selenium WebDriver and Java. It simulates a real-world user journey on Amazon.com, covering everything from basic search functionality to complex End-to-End (E2E) shopping scenarios.


🛠 Tech Stack
Language: Java
Automation Tool: Selenium WebDriver (v4.43.0)
Test Framework: TestNG
Build Tool: Maven
Design Pattern: Page Object Model (POM)


✨ Key Features & Implementation

* Page Object Model (POM): Organized the code into reusable page classes (HomePage, ResultsPage, ProductPage, CartPage) to ensure maintainability.
* Configuration Management: Used a config.properties file and a custom property reader (CustomProp) to manage environment variables like the URL.
* Advanced Synchronisation: Implemented Explicit Waits (WebDriverWait) to handle Amazon's dynamic content and prevent flaky tests.
* Complex Actions:
  * Handled Window Switching (Tabs) during product selection.
  * Automated Sorting functionality (Price: High to Low).
  * Created a Dynamic Loop & Scroll logic to find and interact with specific products in search results.
  * Robust Selectors: Used a mix of CSS Selectors and XPath (including contains and indexing) to handle Amazon's frequently changing DOM.
  * Error Handling: Used try-catch blocks with JavaScript Executors and Keyboard Actions (HOME key) to bypass intercepted elements and pesky address pop-ups.
  * Reporting: Automated Screenshots capture saved in a dedicated folder for every critical step and test failure evidence.


📁 Project Structure
text
├── src
│   ├── main/java/example/Pages        # Page Objects (Logic & Locators)
│   ├── main/resources                 # Config properties
│   └── test/java/example
│       ├── base/BaseTest.java         # Driver setup & Screenshot utility
│       └── tests                      # Test Scenarios (SearchTest, EndToEndTest)
├── screenshots                        # Evidence folder
├── testng.xml                         # Test execution suite
└── pom.xml                            # Dependency management


يُرجى استخدام الرمز البرمجي بحذر.
🚀 How to Run the Tests
Clone the project.
Update config.properties if necessary.
Right-click on testng.xml and select Run, or use the terminal:
bash
mvn test
يُرجى استخدام الرمز البرمجي بحذر.
