package com.learnning;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Chu vi dien tich danh sach hinh tron");
        ArrayList<Circle> circleList = new ArrayList<>();
        circleList.add(new Circle(2));
        circleList.add(new Circle(4));
        circleList.add(new Circle(6));
        for (int i = 0; i < circleList.size(); i++) {
            System.out.printf("Chu vi hinh tron circleList["+i+"]: %.2f%n",circleList.get(i).perimeter());
            System.out.printf("Dien tich hinh tron circleList["+i+"] %.2f%n",circleList.get(i).area());
        }
    }
}