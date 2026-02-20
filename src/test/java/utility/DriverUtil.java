package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class  DriverUtil {
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static WebDriver getDriver(){

        WebDriver localDriver= new ChromeDriver();
        localDriver.manage().window().maximize();
        driver.set(localDriver);
        return driver.get();
    }

    public static void quitDriver(){

        if(driver.get()!=null){
            driver.get().quit();
            driver.remove();

        }

    }


}
