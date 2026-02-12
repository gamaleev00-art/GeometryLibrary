package com.example.GeometryLibrary;

public class Rectangle implements Figure{
    private final Double width;
    private final Double height;

    public Rectangle(Double width, Double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public Double square() {
        return width * height;
    }

    @Override
    public Double perimeter() {
        return (width + height) * 2;
    }
}
