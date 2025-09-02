package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

import java.time.Duration;

/** Класс для страницы заказа */
public class OrderPage {

    WebDriver driver;
    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By errorImgText = By.className("Header_Link__1TAG7");
    private final By orderForm = By.xpath(".//div[starts-with(@class, 'Order_Form')]"); // Форма заказа
    private final By firstNameField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Имя')]"); // Поле Имя
    private final By LastNameField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Фамилия')]"); // Поле Фамилия
    private final By addressField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Адрес')]"); // Поле Адрес
    private final By metroStationField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Станция метро')]"); // Поле Станция метро
    private final By phoneNumberField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Телефон')]"); // Поле Телефон
    private final By commentsField = By.xpath(".//div[starts-with(@class, 'Order_Form')]" +
            "//input[contains(@placeholder,'Комментарий')]"); // Поле Комментарий
    private final By metroStationsList = By.className("select-search__select"); // Доступные станции метро
    private final By metroStationChoice = By.xpath(".//div[@class='select-search__select']" +
            "//div[starts-with(@class,'Order_Text')]"); // Выбор станции метро
    private final By nextBtn = By.xpath(".//div[starts-with(@class, " +
            "'Order_NextButton')]/button"); // Кнопка Далее
    private final By selectedDate = By.className("react-datepicker__day--selected"); // Выбранная дата доставки
    private final By dateField = By.xpath(".//div[starts-with(@class, " +
            "'react-datepicker__input-container')]//input"); // Поле для даты
    private final By rentTermsList = By.className("Dropdown-root"); // Выпадающий список срока аренды
    private final By rentTermsChoice = By.className("Dropdown-option"); // Опция срока аренды
    private final By colorsChoice = By.xpath(".//div[starts-with(@class, " +
            "'Order_Checkboxes')]//label"); // Выбор цвета самоката
    private final By orderButton = By.xpath(".//div[starts-with(@class, 'Order_Buttons')]" +
            "/button[not(contains(@class,'Button_Inverted'))]"); // Кнопка Заказать
    private final By acceptOrderBtn = By.xpath(".//div[starts-with(@class, 'Order_Modal')]" +
            "//button[not(contains(@class,'Button_Inverted'))]"); // Кнопка Да в окне подтверждения заказа
    private final By OrderSuccessMessage = By.xpath(".//div[starts-with(@class, 'Order_Modal')]" +
            "//div[(starts-with(@class,'Order_ModalHeader'))]"); // Сообщение об успешном заказе


    public WebElement getErrorImg(){
        WebElement errorImage = driver.findElement(errorImgText);
        return errorImage;
    }

    public void waitForOrderFormLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(driver.findElement(this.orderForm)));
    }

    private void waitForElementToLoad(By elementToLoad) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(driver.findElement(elementToLoad)));

    }

    public void setFirstName(String FirstName) {
        driver.findElement(this.firstNameField).sendKeys(FirstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(this.LastNameField).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(this.addressField).sendKeys(address);
    }

    public void setMetro(String metro) {
        driver.findElement(this.metroStationField).sendKeys(metro);
        this.waitForElementToLoad(this.metroStationsList);
        this.chooseDropdownElement(this.metroStationChoice, metro);
    }

    public void setPhone(String phone) {
        driver.findElement(this.phoneNumberField).sendKeys(phone);
    }

    public void clickNextBtn() {
        driver.findElement(this.nextBtn).click();
    }

    public void setDate(String date) {
        driver.findElement(this.dateField).sendKeys(date);
        this.waitForElementToLoad(this.selectedDate);
        this.clickSelectedDate();
    }

    public void setRentTerm(String termToChoose) {
        this.clickRentTermOption();
        this.chooseDropdownElement(this.rentTermsChoice, termToChoose);
    }

    public void setColor(String colorToChoose) {
        this.chooseDropdownElement(this.colorsChoice, colorToChoose);
    }

    public void setComment(String comment) {
        driver.findElement(this.commentsField).sendKeys(comment);
    }

    public void placeOrder() {
        this.clickOrderBtn();
        this.waitForElementToLoad(this.acceptOrderBtn);
        this.clickAcceptOrderBtn();
    }

    public String getOrderSuccessMessage() {
        return driver.findElement(this.OrderSuccessMessage).getText();
    }

    private void clickOrderBtn() {
        driver.findElement(this.orderButton).click();
    }

    private void clickAcceptOrderBtn() {
        driver.findElement(this.acceptOrderBtn).click();
    }

    private void chooseDropdownElement(By dropdownElements, String elementToChoose) {
        List<WebElement> elementsFiltered = driver.findElements(dropdownElements);
        for (WebElement element : elementsFiltered) {
            if (element.getText().equals(elementToChoose)) {
                element.click();
                break;
            }
        }
    }

    private void clickSelectedDate() {
        driver.findElement(this.selectedDate).click();
    }

    private void clickRentTermOption() {
        driver.findElement(this.rentTermsList).click();
    }
}
