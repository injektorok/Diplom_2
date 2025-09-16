import clients.Generator;
import clients.UserClient;
import org.junit.jupiter.api.DisplayName;
import models.Credentials;
import models.User;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LoginUserTest {
    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void setUp() {
        userClient = new UserClient();
        user = Generator.getDefaultUser();
    }

    @Test
    @DisplayName("Check status code for login user")
    public void userCanLoginTrue() {
        ValidatableResponse responseCreate = userClient.create(user);
        ValidatableResponse responseLogin = userClient.login(Credentials.from(user));
        accessToken = responseLogin.extract().path("accessToken");
        int statusCode= responseLogin.extract().statusCode();
        String changedEmail=responseLogin.extract().path("email");
        assertEquals("User login status code incorrect", 200, statusCode);
    }

    @After
    public void cleanUp() {
        if (accessToken != null)
            userClient.delete(accessToken);
    }
}