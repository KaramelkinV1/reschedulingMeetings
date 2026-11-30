package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@UtilityClass
public class DataGenerator {

    public static String generateDate(int daysToAdd) {
        return LocalDate.now().plusDays(daysToAdd)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static String generateCity() {
        List<String> cities = List.of("Казань", "Москва", "Санкт-Петербург", "Рязань", "Самара");
        return cities.get(new Random().nextInt(cities.size()));
    }

    public static String generateName(String locale) {
        Faker faker = new Faker(new Locale(locale));
        return (faker.name().lastName() + " " + faker.name().firstName()).replace("ё", "е");
    }

    public static String generatePhone(String locale) {
        Faker faker = new Faker(new Locale(locale));
        return faker.numerify("+7##########"); // формат, который точно примет форма
    }

    @UtilityClass
    public static class Registration {
        public static UserInfo generateUser(String locale) {
            return new UserInfo(generateCity(), generateName(locale), generatePhone(locale));
        }
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}