package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private final WebDriver driver;

    // Кнопка "Заказать" в хедере страницы
    // By.className("Button_Button__ra12g")
    private final By topOrderButton = By.xpath(".//div[starts-with(@class, 'Header_Nav')]//button[text()='Заказать']");

    // Кнопка "Заказать" в нижней части страницы
    // By.className("Button_Middle__1CSJM")
    private final By bottomOrderButton = By.xpath(".//div[contains(@class, 'Home_FinishButton')]//button");

    // Раздел "Вопросы о важном"
    private final By faqSection = By.className("accordion");

    // Динамический локатор вопроса (используем формат с индексом)
    // By.id("accordion__heading-i")
    private String questionLocator = "accordion__heading-%d";

    // Динамический локатор ответа (используем формат с индексом)
    // By.id("accordion__panel-i")
    private String answerLocator = "accordion__panel-%d";

    // Кнопка согласия с куками
    private final By cookieButton = By.id("rcc-confirm-button");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Соглашаемся с куками
    public void acceptCookies() {
        if (driver.findElements(cookieButton).size() > 0) {
            driver.findElement(cookieButton).click();
        }
    }

    // Клик по кнопке "Заказать" в хедере страницы
    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    // Клик по кнопке "Заказать" в нижней части страницы
    public void clickBottomOrderButton() {
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        element.click();
    }

    // Скролл страницы до раздела "Вопросы о важном"
    public void scrollToFaq() {
        WebElement element = driver.findElement(faqSection);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // Клик по вопросу в разделе "Вопросы и ответы" для его раскрытия
    public void clickFaqQuestion(int index) {
        driver.findElement(By.id(String.format(questionLocator, index))).click();
    }

    // Получение текста ответа в разделе "Вопросы и ответы"
    public String getFaqAnswerText(int index) {
        return driver.findElement(By.id(String.format(answerLocator, index))).getText();
    }
}