import java.util.Arrays;
import java.util.Scanner;

public class Quick_sort {
     private static void QuickSort(int[] arr, int low, int high) {
       if(low<high){
        int pivot=partition(arr,low,high);
        QuickSort(arr,low,pivot-1);
        QuickSort(arr,pivot+1,high);

       }
     }
     private static int partition(int[] arr, int low, int high) {
        int pivot=arr[arr.length-1];

        int i=low-1;
        for(int j=low;j<=high-1;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[j];
                arr[j]=arr[j];
                arr[j]=temp;

            }
        }
        int temp=arr[i+1];
        arr[i+1]=pivot;
        pivot=temp;
        
        return i+1;
       
    }
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
        }
        QuickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }

    
    
}
