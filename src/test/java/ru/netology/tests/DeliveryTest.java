package ru.netology.tests;

import com.codeborne.selenide.ClickOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

class DeliveryTest {

    @BeforeEach
    void setup() {
        open("http://localhost:9999");
    }

    @Test
    @DisplayName("Should successful plan and replan meeting")
    void shouldSuccessfulPlanAndReplanMeeting() {
        var validUser = DataGenerator.Registration.generateUser("ru");
        var firstMeetingDate = DataGenerator.generateDate(4);
        var secondMeetingDate = DataGenerator.generateDate(7);

        // --- ПЕРВОЕ ПЛАНИРОВАНИЕ ---
        fillForm(validUser, firstMeetingDate);
        $x("//*[text()='Запланировать']").click(ClickOptions.usingJavaScript());
        $x("//*[contains(text(), 'Успешно')]").shouldBe(visible, Duration.ofSeconds(10));

        // --- ПЕРЕПЛАНИРОВАНИЕ ---
        fillForm(validUser, secondMeetingDate);
        $x("//*[text()='Запланировать']").click(ClickOptions.usingJavaScript());

        // Ждем появления окна перепланирования
        $("[data-test-id='replan-notification']").shouldBe(visible, Duration.ofSeconds(10));

        // Клик по кнопке "Перепланировать" (внутри уведомления)
        $("[data-test-id='replan-notification'] button").click(ClickOptions.usingJavaScript());

        // Проверяем финальный успех
        $x("//*[contains(text(), 'Успешно')]").shouldBe(visible, Duration.ofSeconds(10));
    }

    private void fillForm(ru.netology.delivery.data.DataGenerator.UserInfo user, String date) {
        // Очистка через клавиши (надежнее, чем clear())
        $("[data-test-id='city'] input").click();
        $("[data-test-id='city'] input").sendKeys(Keys.CONTROL + "a");
        $("[data-test-id='city'] input").sendKeys(Keys.BACK_SPACE);
        $("[data-test-id='city'] input").setValue(user.getCity());

        $("[data-test-id='name'] input").click();
        $("[data-test-id='name'] input").sendKeys(Keys.CONTROL + "a");
        $("[data-test-id='name'] input").sendKeys(Keys.BACK_SPACE);
        $("[data-test-id='name'] input").setValue(user.getName());

        $("[data-test-id='phone'] input").click();
        $("[data-test-id='phone'] input").sendKeys(Keys.CONTROL + "a");
        $("[data-test-id='phone'] input").sendKeys(Keys.BACK_SPACE);
        $("[data-test-id='phone'] input").setValue(user.getPhone());

        $("[data-test-id='date'] input").click();
        $("[data-test-id='date'] input").sendKeys(Keys.CONTROL + "a");
        $("[data-test-id='date'] input").sendKeys(Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(date);
        $("[data-test-id='date'] input").sendKeys(Keys.ESCAPE);    }
}
