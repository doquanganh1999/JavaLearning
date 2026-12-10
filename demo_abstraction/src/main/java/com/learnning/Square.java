package com.learnning;

public class Square extends Shape{
    private double sideLength;
    
    public Square() {
    }

    public Square(double sideLength) {
        this.sideLength = sideLength;
    }

    @Override
    public double area() {
        return sideLength * sideLength;
    }

    @Override
    public double perimeter() {
        return 4 * sideLength;
    }

    @Override
    public String type() {
        return "Hinh vuong";
    }
}
