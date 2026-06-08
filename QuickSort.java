import java.util.Scanner;
public class QuickSort{
    public static void quickSort(int[]a,int low,int high){
        if(low<high){
            int  j=partition(a,low,high);
            quickSort(a,low,j-1);
            quickSort(a,j+1,high);
        }
    }
    public static int partition(int[]a,int low,int high){
        int pivot=a[low],i=low+1,j=high;
        while(i<=j){
            while(i<=j&&a[i]<=pivot){
                i++;
            }
            while(i<=j&&a[j]>=pivot){
                j--;
            }
            if(i<j){
                interchange(a,i,j);
            }
        }
        interchange(a,low,j);
        return j;
    }
    public static void interchange(int[]a,int i,int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        quickSort(a,0,a.length-1);
        System.out.println("Sorted Array:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
    }
}