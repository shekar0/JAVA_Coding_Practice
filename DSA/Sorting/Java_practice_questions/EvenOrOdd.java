package Java_practice_questions;

import java.util.Scanner;

public class EvenOrOdd {
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  a value :");
        int a=sc.nextInt();
        if((a & 1)==0){
            System.out.println("Even");
        }
        else{
             System.out.println("Odd");
        }
        sc.close();
     }
}
