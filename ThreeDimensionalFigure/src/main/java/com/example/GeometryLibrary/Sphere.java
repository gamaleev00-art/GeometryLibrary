package com.example.GeometryLibrary;

public class Sphere implements ThreeDimensionalFigure {

    private final Double radius;

    public Sphere(Double radius) {
        this.radius = radius;
    }

    @Override
    public Double volume() {
        return (4 * Math.PI * radius * radius * radius)/3;
    }

    @Override
    public Double square() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public Double perimeter() {
        return 0.0;
    }
}
