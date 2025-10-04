// package Date;

class Datee {
    private int dd,mm,yy;
    private static int count;
    public Datee() {
        dd=18;
        mm=9;
        yy=2003;
        
    }

     public Datee(int dd,int mm,int yy) {
        this.dd=dd;
        this.mm=mm;
        this.yy=yy;
    }
    static{
        count=0;
    }

     public void display()
     {
         System.out.println("the object is created "+count++ +" times");

         System.out.println("the date is " +dd+"/"+mm+"/"+dd);
     }
    
}
