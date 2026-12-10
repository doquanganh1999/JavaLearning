package com.learning;

public class Main {
    public static void main(String[] args) {
        Spare spare = new Spare(5);
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(3,4);
        Triangle triangle = new Triangle(3,4,5);
        System.out.println("Hinh vuong canh "+spare.getSide());
        System.out.println("Chu vi: "+spare.perimeter());
        System.out.println("Dien tich: "+spare.area());
        System.out.println("Hinh tron ban kinh "+circle.getRadius());
        System.out.println("Chu vi: "+circle.perimeter());
        System.out.println("Dien tich: "+circle.area());
        System.out.println("Hinh chu nhat: "+rectangle.getHeight()+"x"+rectangle.getWidth());
        System.out.println("Chu vi: " + rectangle.perimeter());
        System.out.println("Dien tich: "+rectangle.area());
        System.out.println("Hinh tam giac 3 canh ("+triangle.getFirstside()+", "+triangle.getSecondside()+", "+triangle.getThirdside()+")");
        System.out.println("Chu vi: "+triangle.perimeter());
        System.out.println("Dien tich: "+triangle.area());
    }
}