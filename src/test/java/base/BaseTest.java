package base;

import helpers.ConfigLoader;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

@Slf4j
@Getter
public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setupBrowser(){

        if(driver == null){
            BrowserTypes browser = BrowserTypes.valueOf(ConfigLoader.get("browser").toUpperCase());
            driver = DriverFactory.createDriver(browser);
            log.info("<<<Driver is initialized>>>");
        }

        driver.get(ConfigLoader.get("baseUrl"));
        log.info("Browser is opened on the: {}", ConfigLoader.get("baseUrl"));
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown(){
        if (driver != null){
            driver.quit();
            driver = null;
            log.info("Driver is quit");
        }
    }
}
