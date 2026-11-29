package ru.netology.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SuccessPage {

    public void verifySuccess() {
        $("[data-test-id='order-success']")
                .shouldBe(visible);
    }
}