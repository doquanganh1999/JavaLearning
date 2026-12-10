package com.learning;

public class Spare implements ISpare {
    private double sideLength;

    public Spare() {
    }

    public Spare(double sideLength) {
        this.sideLength = sideLength;
    }

    public double getSideLength() {
        return sideLength;
    }

    public void setSideLength(double sideLength) {
        this.sideLength = sideLength;
    }

    @Override
    public double calculatePerimeter(double sideLength) {
        return 4 * sideLength;
    }

    @Override
    public double calculateArea(double sideLength) {
        return sideLength * sideLength;
    }

}
