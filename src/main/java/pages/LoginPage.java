package pages;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static helpers.WaitHandler.waitForElementToBeVisible;

@Slf4j
public class LoginPage extends BasePage{

    @FindBy(css = "#user-name")
    private WebElement usernameInput;

    @FindBy(css = "#password")
    private WebElement passwordInput;

    @FindBy(css = "#login-button")
    private WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public void fillUsernameInput(String text){
        fillInput(usernameInput,text);
        log.info("Login: {} is provided", text);
    }

    public void fillPasswordInput(String text){
        fillInput(passwordInput,text);
        log.info("Password is provided");
    }

    public void clickLogin(){
        loginButton.click();
        log.info("Login button is clicked");
    }

    public String getErrorMessage(){
        waitForElementToBeVisible(driver, errorMessage);
        return errorMessage.getText();
    }
}
