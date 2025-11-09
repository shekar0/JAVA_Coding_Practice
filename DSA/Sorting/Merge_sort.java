import java.util.Arrays;
import java.util.Scanner;

public class Merge_sort{

    public static void MergeSort(int[] arr,int low,int high){
       
        if(low<high){

            int mid=low + (high-low)/2;

            MergeSort(arr,low,mid);
            MergeSort(arr, mid+1, high);

            Merge(arr,low,mid,high);           
        }
        

    }
    public static void Merge(int[] arr,int low,int mid, int high){
        int n1=mid-low+1;
        int n2=high-mid;
        int[] arr1=new int[n1];
        int[] arr2=new int[n2];
        for(int i=0;i<n1;i++){
            arr1[i]=arr[low+i];
        }
        for(int i=0;i<n2;i++){
            arr2[i]=arr[mid+1+i];
        }
        int i=0;
        int j=0;
        int k=low;
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                arr[k]=arr1[i];
                i++;
               
            }
            else{
                arr[k]=arr2[j];
                j++;
                
            }
            k++;
        }
        while(i<n1){
            arr[k]=arr1[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=arr2[j];
            j++;
            k++;
        }
    }
     public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
        }
        MergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}