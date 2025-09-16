package clients;

import io.qameta.allure.Step;
import models.Ingredients;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.List;

public class IngredientsGenerator {

    @Step
    public static Ingredients getDefault() {
        return new Ingredients(List.of("61c0c5a71d1f82001bdaaa6d", "61c0c5a71d1f82001bdaaa6f"));}

    @Step
    public static Ingredients getIncorrect() {
        return new Ingredients(List.of(RandomStringUtils.randomAlphabetic(7)));
    }

    @Step
    public static Ingredients getEmpty() {
        return new Ingredients(List.of());
    }
}