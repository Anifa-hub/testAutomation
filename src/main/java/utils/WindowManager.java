package utils;

import org.openqa.selenium.WebDriver;

public class WindowManager {
    private WebDriver driver;

    // we created this navigation class so that we will no overwrite again
    //driver.navigate() and add the method
    private WebDriver.Navigation navigate;

    public WindowManager(WebDriver driver){
        this.driver = driver;
        navigate = driver.navigate();

    }

    public void goBack(){
        //the way to get to the navigation
        // driver.navigate() and add method according to what you want
       //driver.navigate().back(); since we add navigation class now we can simply use this
        navigate.back();

    }
    public void goForward(){
        navigate.forward();
    }
    public void refreshPge(){
        navigate.refresh();
    }
    public void goTo(String url){
        navigate.to(url);
    }
    //this is for switching to dynamic example 2
    public void switchToDynamicExample2(String tabTittle){
        var windows = driver.getWindowHandles();

    }

    public void switchToTab(String tabTittle){
      var windows=  driver.getWindowHandles();
        System.out.println("Number of windows: "+windows.size());
        System.out.println("Window handles");
        windows.forEach(System.out::println);

        for(String window : windows){
            System.out.println("Switching to window: "+window);
            driver.switchTo().window(window);

            System.out.println("Current window title: " +driver.getTitle());

            if(tabTittle.equals(driver.getTitle())){
                break;
            }

        }
    }

}
