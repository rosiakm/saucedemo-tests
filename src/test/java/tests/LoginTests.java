package tests;

import base.BaseTest;
import helpers.ConfigLoader;
import org.junit.jupiter.api.Test;
import pages.ProductsPage;
import steps.LoginSteps;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTests extends BaseTest {

    @Test
    public void positiveLoginTest(){
        LoginSteps loginSteps = new LoginSteps(getDriver());

        ProductsPage productsPage = loginSteps.loginUser(
                ConfigLoader.get("positiveLogin"),
                ConfigLoader.get("positivePassword"));

        assertThat(getDriver().getCurrentUrl()).isEqualTo(ConfigLoader.get("homePageUrl"));
        assertThat(productsPage.isProductsPageLabelDisplayed())
                .as("Products page should be displayed after successful login")
                .isTrue();
    }

    @Test
    public void negativeUsernameLoginTest(){
        LoginSteps loginSteps = new LoginSteps(getDriver());
        loginSteps.loginUser(
                ConfigLoader.get("negativeLogin"),
                ConfigLoader.get("positivePassword"));

        assertThat(getDriver().getCurrentUrl()).isEqualTo(ConfigLoader.get("baseUrl"));
        assertThat(loginSteps.getLoginErrorMessage()).isEqualTo(ConfigLoader.get("errorMessage"));
    }

    @Test
    public void negativePasswordLoginTest(){
        LoginSteps loginSteps = new LoginSteps(getDriver());
        loginSteps.loginUser(
                ConfigLoader.get("positiveLogin"),
                ConfigLoader.get("negativePassword"));

        assertThat(getDriver().getCurrentUrl()).isEqualTo(ConfigLoader.get("baseUrl"));
        assertThat(loginSteps.getLoginErrorMessage()).isEqualTo(ConfigLoader.get("errorMessage"));
    }

    @Test
    public void negativeUsernameAndPasswordLoginTest(){
        LoginSteps loginSteps = new LoginSteps(getDriver());
        loginSteps.loginUser(
                ConfigLoader.get("negativeLogin"),
                ConfigLoader.get("negativePassword"));

        assertThat(getDriver().getCurrentUrl()).isEqualTo(ConfigLoader.get("baseUrl"));
        assertThat(loginSteps.getLoginErrorMessage()).isEqualTo(ConfigLoader.get("errorMessage"));
    }

}
