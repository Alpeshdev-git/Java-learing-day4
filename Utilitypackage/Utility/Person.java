// package Date;

class Personn {
     String name;
     Datee bdate;

    public Personn() {
        name="Alpesh Chandankhede";
        bdate=new Datee();
    }

    public Personn(String name,int dd,int mm,int yy)
    {
        this.name=name;
        this.bdate=new Datee(dd,mm,yy);
    }
 
    public void display()
    {
        System.out.println("the name of the person is "+name);
        // System.out.println("the date of the person is ");
        bdate.display();
    }
     
}
