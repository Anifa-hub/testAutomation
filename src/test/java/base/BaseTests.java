package base;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.HomePage;
import utils.WindowManager;
import utils.listener.EventReporter;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class BaseTests {
    private WebDriver driver;

    // adding driver for the listener events

    //we are providing a handle in our testlayer of our application
    protected HomePage homePage;
    @BeforeClass
    public void setUp (){
        System.setProperty("webdriver.chrome.driver","resources/chromedriver.exe");
        //setting eventlistner
        WebDriver baseDriver = new ChromeDriver();
        driver = new EventFiringDecorator(new EventReporter()).decorate(baseDriver);

        // this driver was helping us to be specified to use chromedriver
        //driver = new ChromeDriver();

        goHome();

        homePage = new HomePage(driver);

    }
    @BeforeMethod
    public void goHome(){
        // how to open driver
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }

    @AfterMethod
    // this method will take screenshot after every test we run
    public void takeScreenShot(){
        var camera = (TakesScreenshot)driver;
        File screenshot = camera.getScreenshotAs(OutputType.FILE);
       try{
           Files.move(screenshot, new File("resources/screenshot/test.png"));
       } catch (IOException e) {
           e.printStackTrace();
       }
    }

    // when we wait to take records only when the test fail
    public void recordFailure(ITestResult result){
    if(ITestResult.FAILURE == result.getStatus()) {
        var camera = (TakesScreenshot) driver;
        File screenshot = camera.getScreenshotAs(OutputType.FILE);
        try {
            Files.move(screenshot, new File("resources/screenshot/" +result.getName()+".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }

    // method that will give us a handler to the windowManager
    public WindowManager getWindowManager(){
        return new WindowManager(driver);
    }


}


//all of these are must be in the framework
//        //how to manage window like its size
//        driver.manage().window().maximize();
//        System.out.println(driver.getTitle());
//
//        //how to close driver
//       // driver.quit();
//
//        // how to locate multiple elements
//        List<WebElement> links = driver.findElements(By.tagName("a"));
//        System.out.println(links.size());
//
//        //how to locate element
//        WebElement inputLinks = driver.findElement(By.linkText("Inputs"));
//        inputLinks.click();
//public static void main(String[] args){
//    BaseTests test = new BaseTests();
//    test.setUp();
//}
