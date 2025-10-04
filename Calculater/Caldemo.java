
// import utility.math;

public class Caldemo {
     public static void main(String[] args) {
          Utility.math.Calculater c=new Utility.math.Calculater();
          System.out.println("Addition is "+c.Add());
          System.out.println("subtraction is is "+c.Sub());

          Utility.math.Calculater.update(100,200);
  System.out.println("After modifying value ");
          System.out.println("Addition is "+c.Add());
          System.out.println("subtraction is is "+c.Sub());

     }
}
