package clients;

import io.qameta.allure.Step;
import models.Changes;
import models.Credentials;
import models.User;
import org.apache.commons.lang3.RandomStringUtils;

public class Generator {

    @Step
    public static User getDefaultUser() {
        final String userEmail = RandomStringUtils.randomAlphabetic(7) + "@test.ru";
        final String userPassword = RandomStringUtils.randomAlphabetic(7);
        final String userName = RandomStringUtils.randomAlphabetic(7);

        return new User(userEmail, userPassword, userName);
    }

    @Step
    public static User getUserWithoutEmail() {
        final String userEmailE = null;
        final String userPasswordE = RandomStringUtils.randomAlphabetic(7);
        final String userNameE = RandomStringUtils.randomAlphabetic(7);

        return new User(userEmailE, userPasswordE, userNameE);
    }

    @Step
    public static User getUserWithoutPassword() {
        final String userEmailP = RandomStringUtils.randomAlphabetic(7) + "@test.ru";
        final String userPasswordP = null;
        final String userNameP = RandomStringUtils.randomAlphabetic(7);

        return new User(userEmailP, userPasswordP, userNameP);
    }

    @Step
    public static User getUserWithoutName() {
        final String userEmailN = RandomStringUtils.randomAlphabetic(7) + "@test.ru";
        final String userPasswordN = RandomStringUtils.randomAlphabetic(7);
        final String userNameN = null;

        return new User(userEmailN, userPasswordN, userNameN);
    }

    @Step
    public static Credentials getLoginWithIncorrectPassword() {
        final String userEmailL = RandomStringUtils.randomAlphabetic(7) + "@test.ru";
        final String userPasswordL = "NAN";

        return new Credentials(userEmailL, userPasswordL);
    }

    @Step
    public static Credentials getLoginWithIncorrectEmail() {
        final String userEmailPa = "NAN";
        final String userPasswordPa = RandomStringUtils.randomAlphabetic(7);

        return new Credentials(userEmailPa, userPasswordPa);
    }

    @Step
    public static Changes changeData() {
        final String userEmailChange = "johnwick@mail.ru";
        final String userNameChange = "johnwick2024";

        return new Changes(userEmailChange, userNameChange);
    }
}