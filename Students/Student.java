

 class Student {
    private int id;
    private String name;
    private int []marks;

    public Student(int id,String name,int []m)
    {
        this.id=id;
        this.name=name;
        this.marks=m;

    }

    double calAverage()
    {
        double avg=0;
        for(int i=0;i<marks.length;i++)
        {
            avg+=marks[i];
        }
        return avg/marks.length;
    }

    public void display()
    {
        System.out.println("the id is "+id);
        System.out.println("the name is "+name);
        System.out.println("the marks is ");
        for(int i=0;i<marks.length;i++)
        {
            System.err.print(" "+marks[i]);
        }
         System.out.println();
    }
 
    public static void main(String[] args) {
        int []m1={1,2,3,4};
        int []m2={10,20,30,40};
        int []m3={14,22,06,43};
        int []m4={10,200,30,40};
        int []m5={16,24,3,43};
        // Student s=new Student(1,"alpesh",m);
        // s.display();

        Student []s=new Student[5];
        s[0]=new Student(1,"alpesh",m1);
        s[1]=new Student(2,"harshal",m2);
        s[2]=new Student(3,"raj",m3);
        s[3]=new Student(4,"ayyan",m4);
        s[4]=new Student(5,"lol",m5);
        double maxi=s[0].calAverage();
        // System.out.println(maxi);
        Student temp=s[0];
        for(int i=1;i<s.length;i++)
        {
        //    System.out.print(" "+maxi);
            if(maxi<s[i].calAverage())
            {
                maxi=s[i].calAverage();
                temp=s[i];
            }
            // s[i].display();
            // System.out.println();
        }
        System.out.println("The Students with Highest average is");
        temp.display();
        System.out.println("The average is "+maxi);

    }
}
