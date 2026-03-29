package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage {
    private final WebDriver driver;

    // Поле "Имя"
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");
    // Поле "Фамилия"
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    // Поле "Адрес"
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле "Станция метро" (клик для открытия списка)
    private final By metroStationInput = By.xpath(".//input[@placeholder='* Станция метро']");
    // Локатор конкретной станции в выпадающем списке (по названию)
    private String metroOptionTemplate = ".//div[text()='%s']";
    // Поле "Телефон"
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "Далее"
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнение всех полей и клик по кнопке "Далее"
    public void fillPersonalData(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroStationInput).click();
        driver.findElement(By.xpath(String.format(metroOptionTemplate, metro))).click();
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }
}
