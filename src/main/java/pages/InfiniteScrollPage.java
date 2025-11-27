package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class InfiniteScrollPage {
    private WebDriver driver;
    By textBlocks = By.className("iscroll-added");

    public InfiniteScrollPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     * Scrolls unit paragraph with index specified is in view
     * @param index 1-based
     */
    public void scrollToParagraph(int index){

        //this will do normal scroll
        String script = "window.scrollTo(0,document.body.scrollHeight)";
        var jsExecutor = (JavascriptExecutor)driver;
        while (getNumberOfParagraph()< index){
            jsExecutor.executeScript(script);
        }
    }
    public int getNumberOfParagraph(){
        return driver.findElements(textBlocks).size();
    }
}
