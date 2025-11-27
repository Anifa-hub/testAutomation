package alerts;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ContextMenu extends BaseTests {

    @Test
    public void contextMenu(){
        var contextPage = homePage.clickContextMenu();
        contextPage.contextClick();
        assertEquals (contextPage.getText(),"You selected a context menu","incorect alert");
        contextPage.confirmAlert();
    }
}
