
import java.util.Scanner;

// package Array;

public class Array {
    public static void main(String[] args) {
        int []arr;
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the Array");
        n=sc.nextInt();

        arr=new int[n];

        System.out.println("Enter the values in the array");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        int mini=arr[0];
        int maxi=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>maxi)
            {
                maxi=arr[i];
            }
            if(arr[i]<mini)
            {
                mini=arr[i];
            }
        }
        System.out.println("minimum "+mini);
         System.out.println("maximum "+maxi);
    }
}
