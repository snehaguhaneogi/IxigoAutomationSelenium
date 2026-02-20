package utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utility.DriverUtil;


public class ScrollUtil {
    public static void scrollToElement(WebElement element){
        WebDriver driver= DriverUtil.getDriver();
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",element);
    }
}