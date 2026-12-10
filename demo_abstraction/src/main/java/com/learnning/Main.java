package com.learnning;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo Abstraction");
        Rectangle rectangle = new Rectangle(3,2);
        System.out.println("Hinh chu nhat");
        System.out.println("Chu vi: " + rectangle.perimeter());
        System.out.println("Dien tich: " + rectangle.area());
        System.out.println("Hinh vuong");
        Spare spare = new Spare(5);
        System.out.println("Chu vi: "+ spare.perimeter());
        System.out.println("Dien tich: "+spare.area());
        System.out.println("Hinh tron");
        Circle circle = new Circle(2);
        System.out.println("Chu vi: "+circle.perimeter());
        System.out.println("Dien tich: " + circle.area());
    }
}