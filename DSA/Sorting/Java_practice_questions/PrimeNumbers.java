package Java_practice_questions;

import java.util.Scanner;

public class PrimeNumbers {
    public static boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        int a = sc.nextInt();
        for(int i=2;i<a;i++){
                if(isPrime(i)){
                    System.out.print(i+" ");
                }
        }
        sc.close();
    }
}
