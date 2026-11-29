package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import ru.netology.data.OrderInfo;

import static com.codeborne.selenide.Selenide.$;

public class DeliveryPage {

    private final SelenideElement cityInput = $("[data-test-id='city'] input");
    private final SelenideElement nameInput = $("[data-test-id='name'] input");
    private final SelenideElement phoneInput = $("[data-test-id='phone'] input");
    private final SelenideElement dateInput = $("[data-test-id='date'] input");
    private final SelenideElement checkbox = $("[data-test-id='agreement'] .checkbox__box");
    private final SelenideElement submitButton = $("[data-test-id='button']");

    public DeliveryPage fillForm(OrderInfo order) {
        cityInput.setValue(order.getUser().getCity());
        nameInput.setValue(order.getUser().getName());
        phoneInput.setValue(order.getUser().getPhone());
        dateInput.setValue(order.getDate());

        // Закрываем календарь
        dateInput.sendKeys(Keys.ESCAPE);

        return this;
    }

    public DeliveryPage clickCheckbox() {
        checkbox.click();
        return this;
    }

    public void submit() {
        submitButton.click();
    }
}