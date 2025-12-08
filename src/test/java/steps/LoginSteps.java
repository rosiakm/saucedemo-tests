package steps;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginSteps {
    private final WebDriver driver;
    private final LoginPage loginPage;

    public LoginSteps(WebDriver driver){
        this.driver = driver;
        this.loginPage = new LoginPage(driver);
    }

    @Step("Login as user: {login}")
    public ProductsPage loginUser(String login, String password){
        loginPage.fillUsernameInput(login);
        loginPage.fillPasswordInput(password);
        loginPage.clickLogin();
        return new ProductsPage(driver);
    }

    @Step("Read login error message")
    public String getLoginErrorMessage(){
        return loginPage.getErrorMessage();
    }
}
