package Java_practice_questions;

import java.util.Scanner;

public class Fibonacci {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n=sc.nextInt();
        int m1=0,m2=1,m3;
        for(int i=0;i<=n;i++){
                System.out.println(m1);
                m3=m1+m2;
                m1=m2;
                m2=m3;
        }
        sc.close();
     }
}
