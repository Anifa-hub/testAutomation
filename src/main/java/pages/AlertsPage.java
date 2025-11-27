package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage {
    private WebDriver driver;
    private By triggerAlertButton = By.xpath(".//button[text()='Click for JS Alert']");
    private By triggerConfirmButton = By.xpath(".//button[text()='Click for JS Confirm']");
    private By triggerPromptButton = By.xpath(".//button[text()='Click for JS Prompt']");
    private By results = By.id("result");


    public AlertsPage(WebDriver driver){
        this.driver = driver;
    }
    public void triggerAlert(){
       driver.findElement(triggerAlertButton).click();
    }

    //second button
    public void triggerConfirm(){
        driver.findElement(triggerConfirmButton).click();
    }

    //third button
    public void triggerPrompt(){
        driver.findElement(triggerPromptButton).click();
    }
    public void alert_clickToAccept(){
        driver.switchTo().alert().accept();
    }

    // for second button to cancel
    public void alert_clickToDismiss(){
        driver.switchTo().alert().dismiss();
    }

    // for third button to cancel
    public void alert_setInput(String text){
        driver.switchTo().alert().sendKeys(text);
    }

    //get method for sencond button
    public String alert_getText(){
        return driver.switchTo().alert().getText();
    }

    public String getResult(){
        return driver.findElement(results).getText();
    }


}
