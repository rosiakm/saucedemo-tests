package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

@Slf4j
public class DriverFactory {

    public static WebDriver createDriver(BrowserTypes type){
        switch (type){
            case CHROME -> {
                WebDriverManager.chromedriver().setup();
                log.info("Chromedriver is set");
                return new ChromeDriver();
            }

            case EDGE -> {
                WebDriverManager.edgedriver().setup();
                log.info("Edgedriver is set");
                return new EdgeDriver();
            }

            default -> {
                WebDriverManager.chromedriver().setup();
                log.info("Unsupported browser has been set! Chromedriver is set by default");
                return new ChromeDriver();
            }
        }
    }
}
