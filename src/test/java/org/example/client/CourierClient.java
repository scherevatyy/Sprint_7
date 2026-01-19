package org.example.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.model.Courier;
import org.example.model.CourierLoginRequest;

import static io.restassured.RestAssured.given;

public class CourierClient {
    private static final String COURIER_PATH = "/api/v1/courier";
    private static final String LOGIN_PATH = "/api/v1/courier/login";

    @Step("Создание курьера")
    public Response createCourier(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .post(COURIER_PATH)
                .then()
                .extract()
                .response();

    }

    @Step("Логин курьера")
    public Response loginCourier(CourierLoginRequest courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .post(LOGIN_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Удаление курьера с id = {id}")
    public void deleteCourier(String id) {
        given()
                .header("Content-type", "application/json")
                .delete(COURIER_PATH + "/" + id)
                .then()
                .extract()
                .response();
    }
}
