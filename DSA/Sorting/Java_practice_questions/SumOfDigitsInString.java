package Java_practice_questions;

import java.util.Scanner;

public class SumOfDigitsInString {
      public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int sum=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isDigit(ch)){
                sum=sum+Character.getNumericValue(ch);
            }
        }
        System.out.println(sum);
        sc.close();
    }
}
