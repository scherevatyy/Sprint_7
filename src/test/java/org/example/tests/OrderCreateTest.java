package org.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.example.base.BaseTest;
import org.example.client.OrderClient;
import org.example.model.OrderCreateRequest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.hamcrest.Matchers.*;

import java.util.*;

@DisplayName("Создание заказа")
@RunWith(Parameterized.class)
public class OrderCreateTest extends BaseTest {
    private final List<String> colors;
    private final OrderClient orderClient = new OrderClient();
    public OrderCreateTest(List<String> colors) {
        this.colors = colors;
    }

    @Parameterized.Parameters(name = "Цвета: {0}")
    public static Object[][] data() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {null}
        };
    }


    @Test
    @DisplayName("Параметризированный тест создания заказа")
    @Description("Проверка создания заказа с одним цветом, двумя и без")
    public void shouldCreateOrderWithDifferentColors() {
        OrderCreateRequest request = new OrderCreateRequest(colors);

        Response response = orderClient.createOrder(request);

        response.then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}
