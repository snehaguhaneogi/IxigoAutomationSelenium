package pages;

import locators.HomePageLocators;
import org.openqa.selenium.support.PageFactory;
import utility.DriverUtil;
import utility.WaitUtil;

public class HomePage {

    public HomePage(){
        PageFactory.initElements(DriverUtil.getDriver(), HomePageLocators.class);
    }

    public void openUrl(String url){
        DriverUtil.getDriver().get(url);

    }

    public void closePopup(){
        WaitUtil.waitForClickable(DriverUtil.getDriver(),HomePageLocators.popupCloseBtn);
        HomePageLocators.popupCloseBtn.click();
    }

    public void selectTrip(){
        HomePageLocators.oneWayBtn.click();
    }

    public void selectSrc(){
        HomePageLocators.fromBtn.click();
    }

    public void selectDest(){
        HomePageLocators.toBtn.click();
    }

    public void clickDate(){
        HomePageLocators.date.click();
    }




}
