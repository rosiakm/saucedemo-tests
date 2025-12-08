package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage{

    @FindBy(css = "span[data-test='title']")
    private WebElement productsLabel;

    public ProductsPage(WebDriver driver){
        super(driver);
    }

    public boolean isProductsPageLabelDisplayed(){
        return productsLabel.isDisplayed();
    }
}
