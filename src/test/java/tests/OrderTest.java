package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import PageObject.MainPage;
import PageObject.OrderPage;
import PageObject.RentPage;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.stream.Stream;

public class OrderTest {
    private WebDriver driver;

    @ParameterizedTest
    @MethodSource("orderData")
    public void checkOrderFlow(String buttonLocation, String name, String surname, String address,
                               String metro, String phone, String date, String duration,
                               String color, String comment) {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.praktikum-services.ru/");

        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);
        RentPage rentPage = new RentPage(driver);

        mainPage.acceptCookies();

        // Выбор точки входа
        if (buttonLocation.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Заполнение данных клиента
        orderPage.fillPersonalData(name, surname, address, metro, phone);

        // Заполнение данных аренды
        rentPage.fillRentData(date, duration, color, comment);

        // Проверка успешного создания
        Assertions.assertTrue(rentPage.isOrderConfirmed(), "Окно об успешном заказе не появилось!");
    }

    private static Stream<Arguments> orderData() {
        return Stream.of(
                // Набор 1: Верхняя кнопка, Черный самокат
                Arguments.of("top", "Иван", "Иванов", "ул. Мира 10", "Сокольники", "79991234455",
                        "12.10.2024", "сутки", "чёрный жемчуг", "Позвоните за час"),
                // Набор 2: Нижняя кнопка, Серый самокат
                Arguments.of("bottom", "Петр", "Петров", "пр. Ленина 5", "Черкизовская", "89001112233",
                        "15.10.2024", "двое суток", "серая безысходность", "Оставить у подъезда")
        );
    }

    @AfterEach
    public void teardown() {
        if (driver != null) driver.quit();
    }
}

