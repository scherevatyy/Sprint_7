package org.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.example.base.BaseTest;
import org.example.client.CourierClient;
import org.example.model.Courier;
import org.example.model.CourierLoginRequest;
import org.example.model.CourierLoginResponse;
import org.example.utils.TestDataFactory;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.hamcrest.Matchers.*;

import static org.junit.Assert.assertTrue;

@DisplayName("Авторизация курьера")
public class CourierLoginTest extends BaseTest {
    private CourierClient courierClient;
    private Courier courier;
    private int courierId;

    @Before
    public void setUpTest() {
        courierClient = new CourierClient();
        courier = TestDataFactory.randomCourier();

        courierClient.createCourier(courier);
    }

    @Test
    @DisplayName("Успешная авторизация курьера")
    @Description("Проверка успешной авторизации курьера")
    public void courierCanLogin() {
        CourierLoginRequest request =
                new CourierLoginRequest(courier.getLogin(), courier.getPassword());

        CourierLoginResponse response =
                courierClient.loginCourier(request)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CourierLoginResponse.class);

        courierId = response.getId();
        assertTrue(courierId > 0);
    }

    @Test
    @DisplayName("Безуспешная авторизация курьера")
    @Description("Проверка авторизации курьера с неправильным паролем")
    public void loginWithWrongPasswordReturnsError() {

        CourierLoginRequest request =
                new CourierLoginRequest(courier.getLogin(), "wrong_password");

        courierClient.loginCourier(request)
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("Безуспешная авторизация курьера")
    @Description("Проверка авторизации курьера без логина")
    public void loginWithoutLoginReturnsError() {
        CourierLoginRequest request =
                new CourierLoginRequest(null, courier.getPassword());

        courierClient.loginCourier(request)
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("Безуспешная авторизация курьера")
    @Description("Проверка авторизации курьера без пароля")
    public void loginWithoutPasswordReturnsError() {
        CourierLoginRequest request =
                new CourierLoginRequest(courier.getLogin(), null);

        courierClient.loginCourier(request)
                .then()
                .statusCode(anyOf(is(400), is(504)));
    }

    @Test
    @DisplayName("Безуспешная авторизация курьера")
    @Description("Проверка авторизации несуществующего курьера")

    public void loginNonExistentCourierReturnsError() {
        CourierLoginRequest request =
                new CourierLoginRequest("no_such_login", "1234");

        courierClient.loginCourier(request)
                .then()
                .statusCode(404);
    }

    @After
    public void tearDown() {
        if (courierId != 0) {
            courierClient.deleteCourier(String.valueOf(courierId));
        }
    }
}
