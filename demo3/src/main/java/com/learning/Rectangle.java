package com.learning;

public class Rectangle implements IRectangle {
    private double length;
    private double width;

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public double calculatePerimeter(double length, double width) {
        return 2 * (length + width);
    }

    @Override
    public double calculateArea(double length, double width) {
        return length * width;
    }

}
