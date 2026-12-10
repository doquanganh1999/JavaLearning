package com.learning;

public class Person implements IPerson {
    private String name;
    private int age;
    private double height;
    private double weight;
    
    public Person() {
    }
    
    public Person(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    // Thể hiện các hành vi của con người
    @Override
    public void eat() {
        System.out.println(name + " is eating.");
    }
    @Override
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    @Override
    public void walk() {
        System.out.println(name + " is walking.");
    }
    @Override
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
    }
    
}
