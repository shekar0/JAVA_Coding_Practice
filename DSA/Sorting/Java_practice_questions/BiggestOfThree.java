package Java_practice_questions;

import java.util.*;
public class BiggestOfThree {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  a value :");
        int a=sc.nextInt();
        System.out.println("Enter  b value :");
        int b=sc.nextInt();
        
        System.out.println("Enter  c value :");
        int c=sc.nextInt();
        int result=a>b ?((a>c)? a:c):(b>c ? b:c);
        System.out.println("Biggest of three numbers :"+result);
        sc.close();

    }
}
