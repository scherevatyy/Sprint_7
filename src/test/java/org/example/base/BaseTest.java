package org.example.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public abstract class BaseTest {

    protected static final String BASE_URI =
            "https://qa-scooter.praktikum-services.ru";

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.filters(new AllureRestAssured());
    }
}