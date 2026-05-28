// package 28May2026;

import java.util.HashSet;
import java.util.Scanner;

public class CharactersNotInSecondString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String A = sc.next(); 
        String B = sc.next();

        HashSet<Character> bSet = new HashSet<>(); 
        for(int i=0; i<B.length(); i++){
            bSet.add(B.charAt(i));
        }

        StringBuilder C = new StringBuilder(); 
        for(char ch : A.toCharArray()){
            if(!bSet.contains(ch)){
                C.append(ch); 
            }
        }
        System.out.println(C.toString());
        sc.close();
    }
}
