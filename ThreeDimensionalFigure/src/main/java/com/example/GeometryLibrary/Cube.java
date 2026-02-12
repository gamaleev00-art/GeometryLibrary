package com.example.GeometryLibrary;

public class Cube implements ThreeDimensionalFigure {

    private double height;
    private double width;
    private double depth;

    public Cube(double height, double width, double depth) {
        this.height = height;
        this.width = width;
        this.depth = depth;
    }

    @Override
    public Double volume() {
        return height * width * depth;
    }

    @Override
    public Double square() {
        double firstSide = height * width;
        double secondSide = depth * width;
        double thirdSide = height * depth;
        return firstSide + secondSide + thirdSide;
    }

    @Override
    public Double perimeter() {
        double firstSide = height + width;
        double secondSide = depth + width;
        double thirdSide = height + depth;
        return firstSide + secondSide + thirdSide;
    }
}
