package navigation;

import base.BaseTests;
import org.testng.annotations.Test;

public class NavigationTests extends BaseTests {

    @Test

    public void testNavigation(){
        homePage.clickDynamicLoading().clickExample1();
        getWindowManager().goBack();
        getWindowManager().refreshPge();
        getWindowManager().goForward();
        getWindowManager().goTo("https://www.google.com");
    }
    @Test
    public void testSwitchTab(){
        homePage.clickMultipleWindows().clickHere();
        getWindowManager().switchToTab("New Window");
    }
    @Test
    public void testSwitchToDynamicExampleTwo(){
        homePage.clickDynamicLoading().clickToSwitchToDynamicExample2();
        getWindowManager().switchToDynamicExample2("2");

    }
}
