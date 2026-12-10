package com.learning;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bai tap vi du ve mang");
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[10];
        for(int i =0 ;i<a.length;i++){
            System.out.print("Nhap gia tri cua phan tu thu " + i + ": ");
            a[i] = scanner.nextInt();
        }
        int sum = 0, sumeven = 0;
        for(int i = 0;i < a.length; i++){
            System.out.println("Gia tri cua phan tu thu " + i + " la: " + a[i]);
            sum += a[i];
            if(a[i] % 2 == 0){
                sumeven += a[i];
            }
        }
        System.out.println("Tong cac phan tu trong mang la: " + sum);
        System.out.println("Tong cac phan tu chan trong mang la: " + sumeven);
        System.out.println("Tong cac phan tu le trong mang la: " + (sum - sumeven));
    }
}