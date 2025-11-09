package Java_practice_questions;

import java.util.Scanner;

public class FactorialUsingRecursion {
    public static int Factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*Factorial(n-1);
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        int n=sc.nextInt();
        System.out.println(Factorial(n));
        sc.close();
     }
}
