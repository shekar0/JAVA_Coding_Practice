import java.util.Arrays;
import java.util.Scanner;

public class Insertion_sort {
    public static void Insertion_sorting(int[] arr){
        for(int i=1;i<arr.length;i++){
            int current=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                j--;
            }
            arr[j+1]=current;

        }

    }
    public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
        }
        Insertion_sorting(arr);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
    
}
