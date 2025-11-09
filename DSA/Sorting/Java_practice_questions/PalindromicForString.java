package Java_practice_questions;

import java.util.Scanner;

public class PalindromicForString {
    public static boolean isPalindromic(String str){
        String original=str;
        String reversed="";
        for(int i=0;i<str.length();i++){
            reversed=reversed+str.charAt(str.length()-1-i);

        }
        return original.equals(reversed);
    }
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        String str =sc.nextLine();
        if(isPalindromic(str)){
            System.out.println(str+" is Palindromic  ");  
        }
        else{
             System.out.println(str+" is not Palindromic "); 
        }
        sc.close();
    }
}
