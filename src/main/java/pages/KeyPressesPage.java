package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class KeyPressesPage {
    WebDriver driver;
    private By inputfield = By.id("target");
    private By resultText = By.id("result");

    public KeyPressesPage(WebDriver driver){
        this.driver = driver;
    }
    public void enterText(String text){
        driver.findElement(inputfield).sendKeys(text);
    }

    public String getResult(){
        return driver.findElement(resultText).getText();
    }
}
