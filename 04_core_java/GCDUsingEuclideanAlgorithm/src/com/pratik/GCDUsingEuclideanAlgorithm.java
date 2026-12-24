package com.pratik;


public class GCDUsingEuclideanAlgorithm {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) {
        System.out.println("GCD: " + gcd(48, 18));
    }
}
