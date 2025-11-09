package Java_practice_questions;

import java.util.Scanner;

public class ArmstrongNumber {
   public static boolean isArmstrong(int num){
    int original=num;
    int result=0;
    int length=Integer.toString(num).length();
    while(num>0){
        int lastdigit=num%10;
        result=result+(int) Math.pow(lastdigit,length);
        num=num/10;
    }
    return original==result;
   }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        if(isArmstrong(n)){
            System.out.println(n+" is Armstrong number ");  
        }
        else{
             System.out.println(n+" is not Armstong number "); 
        }
        sc.close();

        
    }
}
