package org.example.model;

import java.util.List;

public class OrderCreateRequest {

    private final List<String> color;

    public OrderCreateRequest(List<String> color) {
        this.color = color;
    }

    public List<String> getColor() {
        return color;
    }
}