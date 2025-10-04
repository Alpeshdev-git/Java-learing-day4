package Utility.math;

 public  class Calculater {
     private static int a;
     private static int b;

        static  {
                a=10;
                b=20;
        }
       public  static void update(int num1,int num2)
        {
            a=num1;
            b=num2;
        }
     public static int Add()
     {
             return a+b;
     }

     public static int Sub()
     {
             return a-b;
     }


 }
