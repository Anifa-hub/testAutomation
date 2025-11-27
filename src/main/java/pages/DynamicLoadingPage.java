package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DynamicLoadingPage {
    private WebDriver driver;
    private String linkXpath_Format = ".//a[contains(text(),'%s')]";
    private By link_Example1 = By.xpath(String.format(linkXpath_Format,"Example 1"));
    private By example2 = By.linkText("Example 2: Element rendered after the fact");

    public DynamicLoadingPage(WebDriver driver){
        this.driver = driver;
    }

    public DynamicLoadingExample1Page clickExample1(){
        driver.findElement(link_Example1).click();
        return new DynamicLoadingExample1Page(driver);
    }
    public DynamicLoadingExample2Page clickExample2(){
        driver.findElement(example2).click();
        return new DynamicLoadingExample2Page(driver);
    }

    // trying to switch to new table on example2
    public void clickToSwitchToDynamicExample2(){
        Actions action = new Actions(driver);
        action.contextClick(driver.findElement(example2)).perform();

    }
}
