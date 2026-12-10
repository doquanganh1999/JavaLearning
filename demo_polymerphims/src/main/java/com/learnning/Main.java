package com.learnning;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo Polymerphims");
        PrintController canon = new CanonMachine();
        PrintController lg = new LGMachine();
        canon.print();
        lg.print();
    }
}