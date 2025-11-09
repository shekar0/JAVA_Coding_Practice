package Java_practice_questions;

import java.util.Scanner;

public class CountNumberOFVowels {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String str=sc.nextLine();
        char[] letters=str.toLowerCase().replaceAll(" ","").toCharArray();
        int vowels=0;
        int consonants=0;
        for(char ch:letters){
            if(ch=='a' || ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowels++;
            }
            else if((ch>='a' && ch<='z')){
                consonants++;
            }
        }
        System.out.println(vowels);
        System.out.println(consonants);
        sc.close();
    }
}
