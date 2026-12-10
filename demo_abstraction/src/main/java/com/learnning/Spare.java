package com.learnning;

public class Spare extends Shape{
    private double sideLength;
    
    public Spare() {
    }

    public Spare(double sideLength) {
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
}
