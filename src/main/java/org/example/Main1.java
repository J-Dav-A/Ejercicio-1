package org.example;


public class Main1 {
    public static void main(String[] args) {

        int n = 10; // numero que quiero ver si es triangular

        int suma = 0;
        int i = 1;

        while (suma < n) {
            suma += i;
            i++;
        }

        if (suma == n) {
            System.out.println("SI es triangular");
        }else {
            System.out.println("NO es triangular");
        }
    }
}