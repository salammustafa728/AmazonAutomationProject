Amazon Web Automation Project 🚀


📌 Project Overview


This is a professional-grade web automation framework designed to simulate complex user journeys on Amazon.com. It covers a wide range of scenarios, including dynamic searching, multi-layered filtering, window handling (tabs), and a complete End-to-End (E2E) shopping flow.


🛠 Tech Stack

* Language: Java
* Automation Tool: Selenium WebDriver (v4.43.0)
* Test Framework: TestNG
* Build Tool: Maven
* Design Pattern: Page Object Model (POM)


✨ Key Features & Implementation

* Page Object Model (POM): Strict separation between test logic and UI interactions for maximum maintainability.
* Centralized Synchronization: A dedicated WaitUtils utility handles all explicit waits, ensuring test stability across dynamic content.
* Data-Driven Design: All test inputs (URLs, search terms, brands) are externalized in a config.properties file, allowing easy updates without modifying code.
* Automated Failure Reporting: Integrated TestNG Listeners to automatically capture and save screenshots in the /screenshots folder only when a test fails.
* Structured Test Suites: Tests are organized using Groups (Smoke, Regression) and detailed Descriptions for clear reporting.
* Advanced UI Handling: Robust logic for handling address pop-ups, complex scrolling, and switching between multiple browser tabs.



````
├── src
│   ├── main
│   │   ├── java
│   │   └── resources           # config.properties file
│   └── test
│       └── java
│           └── example
│               ├── base        # BaseTest class
│               ├── Pages       # Page Objects (CartPage, HomePage, etc.)
│               ├── tests       # Test Scenarios (SearchTest, EndToEndTest)
│               └── utils       # Utilities (CustomProp, TestListener, WaitUtils)
├── screenshots                 # Failure evidence (Generated automatically)
├── testng.xml                  # Suite execution manager
└── pom.xml                     # Project dependencies

````

⚙️ Configuration (config.properties)
The framework reads data from src/main/resources/config.properties. Example setup:

```
url=https://amazon.com
searchItem1=Laptop
searchItem2=Smartphone
searchItem3=Headphones
brandName=Sony
```

🚀 Execution

1- Clone the repository.
2- Via IDE: Right-click on testng.xml and select Run
3- Via Terminal:
``mvn clean test
``
