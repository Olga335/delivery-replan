package ru.netology.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ReplanNotificationPage {

    public void clickReplan() {
        $("[data-test-id='replan-notification'] .button")
                .shouldBe(visible)
                .click();
    }
}