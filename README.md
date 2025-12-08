🧪 SauceDemo Automation Tests

UI automation tests for saucedemo.com built with Java, Selenium WebDriver, JUnit 5, AssertJ, Allure Reports, and Page Object Model (POM) architecture.
This project was created for learning purposes and to demonstrate best practices in test automation and framework design.

✅ Tech Stack
  - Java 17
  - Selenium WebDriver 4
  - JUnit 5
  - AssertJ
  - WebDriverManager
  - Allure Reports
  - Lombok
  - Maven
  - Logback (SLF4J)

✅ Project Structure

      src
       ├── main
       │   └── java
       │       ├── base        → driver setup and test base
       │       ├── helpers     → ConfigLoader
       │       ├── pages       → Page Object Model
       │       └── steps       → test steps layer
       │
       └── test
           └── java
               └── tests       → JUnit test classes

✅ Running Tests
▶️ Run all tests:
    
    mvn clean test

✅ Allure Report
➕ Generate and open report:

    mvn allure:serve

The report will automatically open in your browser.

✅ Configuration
Test data and URLs are stored in:

    src/main/resources/config.properties

Example:

    baseUrl=https://www.saucedemo.com
    homePageUrl=https://www.saucedemo.com/inventory.html
    positiveLogin=standard_user
    positivePassword=secret_sauce

✅ Implemented Features
  ✅ Page Object Model (POM)
  ✅ Separate step layer
  ✅ Positive and negative login tests
  ✅ WebDriver factory
  ✅ External configuration via properties file
  ✅ Clear logging with SLF4J
  ✅ Beautiful Allure Reports

✅ Sample Test

    @Test
    public void positiveLoginTest(){
        LoginSteps loginSteps = new LoginSteps(getDriver());
    
        ProductsPage productsPage = loginSteps.loginUser(
                ConfigLoader.get("positiveLogin"),
                ConfigLoader.get("positivePassword"));
    
        assertThat(getDriver().getCurrentUrl())
                .isEqualTo(ConfigLoader.get("homePageUrl"));
    
        assertThat(productsPage.isProductsPageLabelDisplayed())
                .isTrue();
    }

✅ Notes
  The project uses the latest stable versions of Selenium and JUnit 5.
  ChromeDriver is automatically managed by WebDriverManager.
  Tests are stable and do not depend on execution order.
