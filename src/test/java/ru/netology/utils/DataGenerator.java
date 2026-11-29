package ru.netology.delivery.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

public class DataGenerator {
    private DataGenerator() {
    }

    // Форматтер для даты (как в задании: dd.MM.yyyy)
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    // Массив валидных городов, чтобы не ловить баги на валидации
    private static final String[] VALID_CITIES = {
            "Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань",
            "Нижний Новгород", "Челябинск", "Самара", "Омск", "Ростов-на-Дону"
    };

    public static String generateDate(int shift) {
        // Добавляем к текущей дате shift дней и форматируем
        LocalDate date = LocalDate.now().plusDays(shift);
        return date.format(FORMATTER);
    }

    public static String generateCity(Faker faker) {
        // Генерируем случайный город из списка валидных
        Random random = new Random();
        int index = random.nextInt(VALID_CITIES.length);
        return VALID_CITIES[index];
    }

    public static String generateName(Faker faker) {
        // Генерируем имя (можно использовать русскую локаль)
        return faker.name().fullName();
    }

    public static String generatePhone(Faker faker) {
        // Генерируем телефон в формате +7XXXXXXXXXX
        // faker.number().digits(10) создаст 10 случайных цифр
        return "+7" + faker.number().digits(10);
    }

    public static class Registration {
        private static Faker faker;

        private Registration() {
        }

        public static UserInfo generateUser(String locale) {
            faker = new Faker(new Locale(locale));
            String city = generateCity(faker);
            String name = generateName(faker);
            String phone = generatePhone(faker);
            return new UserInfo(city, name, phone);
        }
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}