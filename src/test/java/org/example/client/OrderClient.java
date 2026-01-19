package org.example.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class OrderClient {
    private static final String ORDER_PATH = "/api/v1/orders";

    @Step("Создание заказа")
    public Response createOrder(Object orderRequest) {
        return given()
//                .log().all()
                .header("Content-type", "application/json")
                .body(orderRequest)
                .post(ORDER_PATH)
                .then()
//                .log().all()
                .extract()
                .response();
    }

    @Step("Получение списка заказов")
    public Response getOrders() {
        return given()
                .get(ORDER_PATH);
    }
}
