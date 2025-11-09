package Java_practice_questions;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FrequencyOfCharcters {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine().toLowerCase().replaceAll(" ","");
    Map<Character,Integer> frequencyMap=new LinkedHashMap<>();
    for(char ch:str.toCharArray()){
        frequencyMap.put(ch,frequencyMap.getOrDefault(ch,0)+1);
    }
    System.out.println("Frequencies of charcters :");
    for(Map.Entry<Character,Integer> entry:frequencyMap.entrySet()){
        System.out.print(entry.getKey()+"->"+entry.getValue()+" ");
    }
    sc.close();
   }
}
