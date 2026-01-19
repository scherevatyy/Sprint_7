package org.example.utils;

import org.example.model.Courier;

import java.util.UUID;

public class TestDataFactory {
    public static Courier randomCourier() {
        return new Courier(
                randomLogin(),
                randomPassword(),
                randomFirstName()
        );
    }

    public static Courier courierWithoutPassword() {
        return new Courier(
                randomLogin(),
                null,
                randomFirstName()
        );
    }

    public static Courier courierWithoutLogin() {
        return new Courier(
                null,
                randomPassword(),
                randomFirstName()
        );
    }

    public static Courier courierWithoutFirstName() {
        return new Courier(
                randomLogin(),
                randomPassword(),
                null
        );
    }

    private static String randomLogin() {
        return "login_" + UUID.randomUUID();
    }

    private static String randomPassword() {
        return "password_" + UUID.randomUUID();
    }

    private static String randomFirstName() {
        return "name_" + UUID.randomUUID();
    }
}
