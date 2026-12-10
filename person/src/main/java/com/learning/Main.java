package com.learning;

public class Main {
    public static void main(String[] args) {
        System.out.println("Thong tin lop T2610E!");
        Person linhnm = new Person();
        linhnm.setName("Nguyen My Linh");
        linhnm.setAge(20);
        linhnm.setHeight(1.65);
        linhnm.setWeight(50);
        linhnm.eat();
        linhnm.sleep();
        linhnm.walk();
        linhnm.displayInfo();

        Person thuqt = new Person();
        thuqt.setName("Quynh Thu");
        thuqt.setAge(20);
        thuqt.setHeight(1.60);
        thuqt.setWeight(45);
        thuqt.eat();
        thuqt.sleep();
        thuqt.walk();
        thuqt.displayInfo();

        HomeSapiens john = new HomeSapiens();
        john.setName("John");
        john.setAge(30);
        john.setHeight(1.75);
        john.setWeight(70);
        john.eat();
        john.sleep();
        john.walk();
        john.displayInfo();

        Neaderthal grug = new Neaderthal();
        grug.setName("Grug");
        grug.setAge(40);
        grug.setHeight(1.80);
        grug.setWeight(80);
        grug.eat();
        grug.sleep();
        grug.walk();
        grug.displayInfo();

    }
}