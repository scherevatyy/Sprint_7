package org.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.example.base.BaseTest;
import org.example.client.CourierClient;
import org.example.model.Courier;
import org.example.model.CourierLoginRequest;
import org.example.utils.TestDataFactory;
import org.junit.After;
import org.junit.Test;
import io.qameta.allure.Allure;

import static org.hamcrest.Matchers.*;

@DisplayName("Создание курьера")
public class CourierCreateTest extends BaseTest {
    private Integer courierId;
    private final CourierClient courierClient = new CourierClient();


    @Test
    @DisplayName("Создание корректного курьера")
    @Description("Проверка успешного создания курьера")
    public void shouldCreateCourier() {
        Courier courier = TestDataFactory.randomCourier();

        Response createResponse = courierClient.createCourier(courier);
        createResponse
                .then()
                .statusCode(201)
                .body("ok", is(true));

        CourierLoginRequest loginRequest =
                new CourierLoginRequest(courier.getLogin(), courier.getPassword());

        Response loginResponse = courierClient.loginCourier(loginRequest);
        courierId = loginResponse
                .then().statusCode(200)
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("Запрет создания курьера")
    @Description("Проверка создания курьера c теми же авторизационными данными")
    public void shouldNotCreateDuplicateCourier() {
        Courier courier = TestDataFactory.randomCourier();

        courierClient.createCourier(courier)
                .then()
                .statusCode(201);

        courierClient.createCourier(courier)
                .then()
                .statusCode(409);
    }

    @Test
    @DisplayName("Создание курьера без параметров")
    @Description("Проверка создания курьера без логина")
    public void shouldNotCreateCourierWithoutLogin() {
        Courier courier = TestDataFactory.courierWithoutLogin();

        courierClient.createCourier(courier)
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("Создание курьера без параметров")
    @Description("Проверка создания курьера без пароля")
    public void shouldNotCreateCourierWithoutPassword() {
        Courier courier = TestDataFactory.courierWithoutPassword();

        courierClient.createCourier(courier)
                .then()
                .statusCode(400);
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.deleteCourier(courierId.toString());
        }
    }

}
