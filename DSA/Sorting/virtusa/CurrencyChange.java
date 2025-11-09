package virtusa;

import java.util.Scanner;

public class CurrencyChange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();

        int[] denominations={2000,1000,500,200,100,50,10,5,2,1};
        for(int denom: denominations){
             int count=amount/denom;
             if(count>0){
                System.out.println(denom+" : "+count);
                amount=amount%denom;
             }
        }
        sc.close();
    }
}
