import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class WebinarAdditionalTests extends BaseTest{

    @Test
    public void errorStatusTest(){
        mainPage.openPage();
        mainPage.clickStatusBtn();
        mainPage.setStatusNumberField("000");
        mainPage.clickGoBtn();

        assertTrue("Сообщения об ошибке нет", orderPage.getErrorImg().isDisplayed()); //Сравниваем ФР и ОР

    }
}
