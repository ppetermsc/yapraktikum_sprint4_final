import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import page.MainPage;
import page.OrderPage;
import org.hamcrest.MatcherAssert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import page.TestDataProvider;

import static org.hamcrest.CoreMatchers.containsString;

/** Класс теста позитивных сценариев заказа, браузер Google Chrome */
@RunWith(Parameterized.class)
public class OrderTests extends BaseTest{

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String rentTerm;
    private final String color;
    private final String comment;

    private final String expectedSuccessOrderText = "Заказ оформлен";

    public OrderTests(String name, String surname, String address, String metro, String phone, String date,
            String rentTerm, String color, String comment) {
        this.firstName = name;
        this.lastName = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rentTerm = rentTerm;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters(name = "Позитивные сценарии оформления заказа. Пользователь: {0} {1}")
    public static Object[][] setOrderData() {
        return TestDataProvider.getOrderTestData();
    } // Параметризованный тест для двух позитивных сценариев заказа (в Гугл Хром падает)

    @Before
    public void startUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(MainPage.URL);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void headerBtnSuccessOrderTest() {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.clickAcceptookieBtn();
        mainPage.clickOrderBtnHeader();
        makeOrder(orderPage);

        MatcherAssert.assertThat(
                "Проблемы с созданием нового заказа",
                orderPage.getOrderSuccessMessage(),
                containsString(this.expectedSuccessOrderText)
        );
    }

    @Test
    public void footerBtnSuccessOrderTest() {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.clickAcceptookieBtn();
        mainPage.clickOrderBtnFooter();
        makeOrder(orderPage);

        MatcherAssert.assertThat(
                "Проблемы с созданием нового заказа",
                orderPage.getOrderSuccessMessage(),
                containsString(this.expectedSuccessOrderText)
        );
    }

    private void makeOrder(OrderPage orderPage) {
        orderPage.waitForOrderFormLoad();

        orderPage.setFirstName(this.firstName);
        orderPage.setLastName(this.lastName);
        orderPage.setAddress(this.address);
        orderPage.setMetro(this.metro);
        orderPage.setPhone(this.phone);

        orderPage.clickNextBtn();

        orderPage.setDate(this.date);
        orderPage.setRentTerm(this.rentTerm);
        orderPage.setColor(this.color);
        orderPage.setComment(this.comment);

        orderPage.placeOrder();
    }
}