package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RentPage {
    private final WebDriver driver;

    // Поле "Когда привезти самокат"
    private final By dateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Поле "Срок аренды"
    private final By durationDropdown = By.className("Dropdown-control");
    // Локатор варианта срока аренды (например, "сутки")
    private String durationOptionTemplate = ".//div[@class='Dropdown-option' and text()='%s']";
    // Чекбокс цвета самоката
    private String colorCheckboxTemplate = ".//label[text()='%s']/input";
    // Поле "Комментарий для курьера"
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Кнопка "Заказать"
    private final By finalOrderButton = By.xpath(".//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");
    // Кнопка подтверждения заказа "Да" в модалке
    private final By confirmButton = By.xpath(".//button[text()='Да']");
    // Заголовок модального окна об успешном заказе
    private final By orderFinishedHeader = By.xpath(".//div[contains(@class, 'Order_ModalHeader')]");

    public RentPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнение всех полей и клики по кнопкам
    public void fillRentData(String date, String duration, String color, String comment) {
        driver.findElement(dateInput).sendKeys(date, Keys.ENTER);
        driver.findElement(durationDropdown).click();
        driver.findElement(By.xpath(String.format(durationOptionTemplate, duration))).click();
        driver.findElement(By.xpath(String.format(colorCheckboxTemplate, color))).click();
        driver.findElement(commentInput).sendKeys(comment);
        driver.findElement(finalOrderButton).click();
        driver.findElement(confirmButton).click();
    }

    // Проверка подтверждения, что заказ оформлен
    public boolean isOrderConfirmed() {
        // Ждем до 10 секунд появления заголовка об успешном заказе
        WebElement confirmationHeader = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderFinishedHeader));
        return driver.findElement(orderFinishedHeader).getText().contains("Заказ оформлен");
    }
}

