package com.learnning;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("For each danh sach hinh");
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2));
        shapes.add(new Square(5));
        shapes.add(new Rectangle(5, 2));
        for (Shape shape : shapes) {
            System.out.println(shape.type());
            System.out.printf("Chu vi: %.2f%n",shape.perimeter());
            System.out.printf("Dien tich: %.2f%n",shape.area());
        }
    }
}