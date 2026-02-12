package com.example.GeometryLibrary;

public class Triangular implements Figure {
    private final Double a;
    private final Double b;
    private final Double c;

    public Triangular(Double a, Double b, Double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public Double square() {
        Double p = perimeter() / 2;
        return Math.sqrt(p*(p-a)*(p-b)*(p-c));
    }

    @Override
    public Double perimeter() {
        return a + b + c;
    }

    public String triangularFlag() {
        if(a+b>c||b+c>a||a+c>b)
            return "Из этих сторон получится треугольник";
        else
            return "Стороны не соответствуют теореме неравенства треугольников";
    }
}
