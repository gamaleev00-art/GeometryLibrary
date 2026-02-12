package com.example.GeometryLibrary;

public class Circle implements Figure {

    private final Double radius;

    public Circle(Double radius) {
        this.radius = radius;
    }

    @Override
    public Double square() {
        return Math.PI * radius * radius;
    }

    @Override
    public Double perimeter() {
        return 2 *  Math.PI * radius;
    }
}
