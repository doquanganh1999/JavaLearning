package com.learning;

public class Main {
    public static void main(String[] args) {
        Spare spare = new Spare();
        spare.setSideLength(5);
        double perimeter = spare.calculatePerimeter(spare.getSideLength());
        double area = spare.calculateArea(spare.getSideLength());
        System.out.println("Spare has side length: " + spare.getSideLength());
        System.out.println("Perimeter of the square: " + perimeter);
        System.out.println("Area of the square: " + area);
        Rectangle rectangle = new Rectangle();
        rectangle.setLength(4);
        rectangle.setWidth(6);
        System.out.println("Rectangle has length: " + rectangle.getLength() + " and width: " + rectangle.getWidth());
        double rectanglePerimeter = rectangle.calculatePerimeter(rectangle.getLength(), rectangle.getWidth());
        double rectangleArea = rectangle.calculateArea(rectangle.getLength(), rectangle.getWidth());
        System.out.println("Perimeter of the rectangle: " + rectanglePerimeter);
        System.out.println("Area of the rectangle: " + rectangleArea);
    }
}