package com.learning;

public class Main {
    public static void main(String[] args) {
        System.out.println("Vi du ve mang");
        int [] sothuc = new int[10];
        sothuc[0] = 5;
        sothuc[1] = 10;
        sothuc[2] = 15;
        sothuc[3] = 20;
        sothuc[4] = 25;
        sothuc[5] = 30;
        sothuc[6] = 35;
        sothuc[7] = 40;
        sothuc[8] = 45;
        sothuc[9] = 50;

        for(int i=0;i<sothuc.length;i++){
            System.out.println("Gia tri cua phan tu thu " + i + " la: " + sothuc[i]);
        }
    }
}