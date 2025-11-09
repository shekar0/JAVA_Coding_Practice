package Java_practice_questions;

import java.util.Scanner;

public class PalindromeForNumber {
    public static boolean isPalindromic(int num){
        int original=num;
        int reversed=0;
        while(num>0){
            int lastDigit=num%10;
            reversed=reversed*10+lastDigit;
            num=num/10;

        }
        return original==reversed;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        if(isPalindromic(n)){
            System.out.println(n+" is Palindromic number ");  
        }
        else{
             System.out.println(n+" is not Palindromic number "); 
        }
        sc.close();

        
    }
}
