package ru.netology.tests;

import com.codeborne.selenide.Selectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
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

        // 1. Заполнение города
        $("[data-test-id='city'] input").setValue(validUser.getCity());

        // 2. Заполнение даты (очистка через клавиши)
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(firstMeetingDate);

        // 3. Имя и телефон
        $("[data-test-id='name'] input").setValue(validUser.getName());
        $("[data-test-id='phone'] input").setValue(validUser.getPhone());

        // 4. Чекбокс
        $("[data-test-id='agreement']").click();

        // 5. Клик по кнопке
        $(Selectors.byText("Запланировать")).click();

        // 6. Проверка успеха
        $("[data-test-id='success-notification'] .notification__content")
                .shouldHave(exactText("Встреча успешно запланирована на " + firstMeetingDate))
                .shouldBe(visible);

        // --- ПЕРЕПЛАНИРОВАНИЕ ---

        // 7. Заполнение даты заново
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(secondMeetingDate);

        // 8. Клик по кнопке
        $(Selectors.byText("Запланировать")).click();

        // 9. Ожидание окна перепланирования и клик по "Перепланировать"
        // Сначала ждем, пока само уведомление станет видимым
        $("[data-test-id='replan-notification']")
                .shouldBe(visible, Duration.ofSeconds(10));

        // Теперь проверяем текст (используем text, а не exactText, чтобы не споткнуться о переносы строк)
        $("[data-test-id='replan-notification'] .notification__content")
                .shouldHave(text("У вас уже запланирована встреча на другую дату. Перепланировать?"));

        // Клик по кнопке "Перепланировать"
        $("[data-test-id='replan-notification'] button").click();

        // 10. Проверка финального успеха
        $("[data-test-id='success-notification'] .notification__content")
                .shouldHave(exactText("Встреча успешно запланирована на " + secondMeetingDate))
                .shouldBe(visible);
    }
}