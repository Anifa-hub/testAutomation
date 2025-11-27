package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;




public class TaskOne {
    private WebDriver driver;
    public void automation(){
        System.setProperty("webDriver.chrome.driver","resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        WebElement shifting = driver.findElement(By.linkText("Shifting Content"));
        shifting.click();
       WebElement firstExample = driver.findElement(By.linkText("Example 1: Menu Element"));
       firstExample.click();
        List<WebElement> links = driver.findElements(By.tagName("li"));
        System.out.println(links.size());
    }
    public static void main(String[]args){
        TaskOne task = new TaskOne();
        task.automation();
    }
}
