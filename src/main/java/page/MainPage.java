package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    public static  final String URL = "https://qa-scooter.praktikum-services.ru/";

    private By goBtn = By.xpath("//button[text()='Go!']");
    private By inputStatus = By.cssSelector("input[placeholder='Введите номер заказа']");
    private By statusBtn = By.className("Header_Link__1TAG7");
    private final By faqHeader = By.className("accordion__heading"); //хидер выпадающего списка
    private final By faqQuestions = By.xpath(".//div[@class='accordion__panel']/p"); //опция выпадающего списка
    private final By orderBtnHeader = By.xpath(".//div[starts-with(@class, " +
            "'Header_Nav')]//button[starts-with(@class, 'Button_Button')]"); //кнопка Заказать хидера
    private final By orderBtnFooter = By.xpath(".//div[starts-with(@class, " +
            "'Home_RoadMap')]//button[starts-with(@class, 'Button_Button')]"); //вторая кнопка Заказать
    private final By acceptCookieBtn = By.id("rcc-confirm-button"); //кнопка принять куки

    public void clickGoBtn() {
        driver.findElement(goBtn).click();
    }

    public void setStatusNumberField(String number) {
        driver.findElement(inputStatus).sendKeys(number);
    }

    public void clickStatusBtn() {
        driver.findElement(statusBtn).click();
    }

    public void openPage() {
        driver.get(URL);
    }

    public void waitForFaqDropdownItemLoad(int index) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(driver.findElements(this.faqQuestions).get(index)));
    }

    public void clickAcceptookieBtn() {
        driver.findElement(acceptCookieBtn).click();
    }

    public String getFaqDropDownHeaderText(int index) {
        return driver.findElements(this.faqHeader).get(index).getText();
    }

    public String getDropdownFaqQuestionText(int index) {
        return driver.findElements(this.faqQuestions).get(index).getText();
    }

    public void clickDropdownFaqQuestion(int index) {
        driver.findElements(this.faqHeader).get(index).click();
    }

    public boolean isDropdownElementDisplayed(int index) {
        return driver.findElements(this.faqQuestions).get(index).isDisplayed();
    }

    public void clickOrderBtnHeader() {
        driver.findElement(this.orderBtnHeader).click();
    }

    public void clickOrderBtnFooter() {
        driver.findElement(this.orderBtnFooter).click();
    }

}
