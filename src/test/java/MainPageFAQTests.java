import page.MainPage;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.chrome.ChromeDriver;
import org.hamcrest.MatcherAssert;
import page.TestDataProvider;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.fail;

/** Класс для проверки выпдаающего списка FAQ на главной странице */
@RunWith(Parameterized.class)
public class MainPageFAQTests extends BaseTest{

    private final int questionNumber; // Номер вопроса в выпадающем списке

    private final String expectedQuestionText; // Ожидаемый текст вопроса

    private final String expectedAnswerText; // Ожидаемый текст ответа

    public MainPageFAQTests(int questionNumber, String expectedQuestionText, String expectedAnswerText) {
        this.questionNumber = questionNumber;
        this.expectedQuestionText = expectedQuestionText;
        this.expectedAnswerText = expectedAnswerText;
    }

    @Parameterized.Parameters(name = "Текст в блоке\"Вопросы о важном\". Проверяемый элемент: {1}")
    public static Object[][] setTestData() {
        return TestDataProvider.getFAQTestData(); //параметризованный тест на соответствие вопросов и ответов
    }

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
    public void faqQuestionAnswerMatchTest() {              // Баг: последний вопрос не проходит тест
        MainPage mainPage = new MainPage(this.driver);

        mainPage.clickAcceptookieBtn();

        mainPage.clickDropdownFaqQuestion(this.questionNumber);
        mainPage.waitForFaqDropdownItemLoad(this.questionNumber);

        if (mainPage.isDropdownElementDisplayed(this.questionNumber)) {
            MatcherAssert.assertThat("Ошибка в тексте вопроса # " + this.questionNumber,
                    this.expectedQuestionText,
                    equalTo(mainPage.getFaqDropDownHeaderText(this.questionNumber))
            );
            MatcherAssert.assertThat("Ошибка в тексте ответа #" + this.questionNumber,
                    this.expectedAnswerText,
                    equalTo(mainPage.getDropdownFaqQuestionText(this.questionNumber))
            );
        }
        else {
            fail("Вопрос # " + this.questionNumber + "не загружается");
        }
    }
}
