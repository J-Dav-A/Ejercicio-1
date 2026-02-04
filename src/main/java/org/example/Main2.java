package org.example;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // -> ASI debo inicializar el scanner
        System.out.print("Introduce un número: ");
        int n = sc.nextInt(); // numero que quiero comprobar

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
