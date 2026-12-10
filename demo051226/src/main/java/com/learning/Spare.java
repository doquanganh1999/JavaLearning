package com.learning;

public class Spare implements IShape, ISpare{
    private double side;
    
    public Spare() {
    }

    public Spare(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }

    @Override
    public double getSide() {
        return side;
    }

}
