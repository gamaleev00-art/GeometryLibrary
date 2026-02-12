package com.example.GeometryLibrary;

public class GeometryUtils {
    public static Double convertMetersToCentimeters(double meters){
        return meters * 100;
    }

    public static String compareSquare(Double firstFigure, Double secondFigure){
        int answer = firstFigure.compareTo(secondFigure);
        if(answer == 0){
            return "Фигуры равны";
        } else if (answer < 0){
            return "Вторая фигура больше первой";
        } else {
            return "Первая фигура больше второй";
        }
    }
}
