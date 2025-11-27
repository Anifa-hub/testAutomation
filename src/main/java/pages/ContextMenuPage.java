package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public class ContextMenuPage {
    private WebDriver driver;
    private By emptyBox = By.id("hot-spot");

    public ContextMenuPage(WebDriver driver){
        this.driver = driver;
    }

    public void contextClick(){
        Actions actions = new Actions(driver);

        // method for right click contextClick
        actions.contextClick(driver.findElement(emptyBox)).perform();


    }
    public String getText(){
      return  driver.switchTo().alert().getText();

    }
    public void confirmAlert(){
        driver.switchTo().alert().accept();

    }


}
