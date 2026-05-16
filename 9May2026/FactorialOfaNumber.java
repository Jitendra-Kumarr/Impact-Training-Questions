// package 9May2026;

import java.util.Scanner;

public class FactorialOfaNumber {
    public static long factss(long n){
        if(n <= 1){
            return 1; 
        }
        return n * factss(n-1); 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        long n = sc.nextInt(); 

        System.out.println(factss(n));
    }
}
