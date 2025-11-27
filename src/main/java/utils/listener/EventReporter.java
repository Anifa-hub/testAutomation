package utils.listener;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class EventReporter implements WebDriverListener {

    @Override
    public void beforeClick(WebElement element) {
        System.out.println("Clicking on " + element.getText());
    }

    @Override
    public void afterFindElement(WebDriver driver, By locator, WebElement result) {
        System.out.println("now we find the element which is " + result.getText());
    }
}
