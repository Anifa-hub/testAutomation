package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingExample2Page {
    private WebDriver driver;
    private By startButton2 = By.cssSelector("#start button");
    private By loadingIndicator2 = By.id("loading");
    private By loadedText2 = By.id("finish");

    public DynamicLoadingExample2Page(WebDriver driver){
        this.driver = driver;
    }

    public void clickStart2(){
        driver.findElement(startButton2).click();
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait2.until(ExpectedConditions.invisibilityOf(
                driver.findElement(loadingIndicator2)));
    }
    public String getLoadedText2(){
        return driver.findElement(loadedText2).getText();
    }


}
