package org.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.example.base.BaseTest;
import org.example.client.OrderClient;
import org.junit.Test;

import static org.hamcrest.Matchers.*;

@DisplayName("Получение списка заказов")
public class OrderListTest extends BaseTest {

    private final OrderClient orderClient = new OrderClient();


    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверка получения списка заказов")
    public void shouldReturnOrdersList() {
        orderClient.getOrders()
                .then()
                .statusCode(200)
                .body("orders", not(empty()));
    }
}