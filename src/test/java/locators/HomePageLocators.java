package locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageLocators {

    @FindBy(xpath = "//button[id='closeButton']")
    public static WebElement popupCloseBtn;

    @FindBy(xpath = "//button[text()='One Way']")
    public static WebElement oneWayBtn;

    @FindBy(xpath="//p[@data-testid='originId']")
    public static WebElement fromBtn;

    @FindBy(xpath="//p[@data-testid='destinationId']")
    public static WebElement toBtn;

    @FindBy(xpath="//p[@data-testid='departureDate']")
    public static WebElement date;

    @FindBy(xpath="//button[contains(@class,'prev-button')]")
    public static WebElement prevBtn;

    @FindBy(xpath="//button[contains(@class,'next-button')]")
    public static WebElement nxtBtn;





}
