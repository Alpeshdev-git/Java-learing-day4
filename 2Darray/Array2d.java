
import java.util.Scanner;

 class Array2d {
     public static void main(String[] args) {
         int [][]arr;
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the Array");
        n=sc.nextInt();
        int m=sc.nextInt();

        arr=new int[n][m];
        System.out.println("Enter the values of the Array");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }

        int sum=0;
         for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
               sum+= arr[i][j];
            }
        }
        System.out.println("The sum is "+sum);

         for(int i=0;i<n;i++)
        {
            int rowsum=0;
            for(int j=0;j<m;j++)
            {
               rowsum+= arr[i][j];
            }
            System.out.println("The rowsum is "+rowsum);
        }

        for(int i=0;i<n;i++)
        {
            int colsum=0;
            for(int j=0;j<m;j++)
            {
               colsum+= arr[j][i];
            }
            System.out.println("The sum is "+colsum);
        }

     }
}
