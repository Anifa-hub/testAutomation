package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WysiwygEditorPage {
    private WebDriver driver;
    private String editorIFrame = "mce_0_ifr";
    private By textArea = By.id("tinymce");
    private By decreaseIndentButton = By.cssSelector("#mceu_12 button");

    public WysiwygEditorPage(WebDriver driver){
        this.driver = driver;

    }
    public void clearTextArea(){
        SwitchToEditArea();
        driver.findElement(textArea).clear();
        switchToMainArea();
    }

    public void setTextArea(String text){
        SwitchToEditArea();
        driver.findElement(textArea).sendKeys(text);
        switchToMainArea();
    }
    public String getTextFromEditor(){
        SwitchToEditArea();
      String text = driver.findElement(textArea).getText();
      switchToMainArea();
      return text;

    }

    public void decreaseIndention(){
        driver.findElement(decreaseIndentButton).click();
    }

    private void SwitchToEditArea(){
        driver.switchTo().frame(editorIFrame);

    }

    private void switchToMainArea(){
        driver.switchTo().parentFrame();
    }
}
