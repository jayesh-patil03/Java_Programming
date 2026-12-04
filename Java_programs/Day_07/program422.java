
import java.util.ArrayList;
import java.util.Iterator;

class program422
{
    public static void main(String A[])
    {
        ArrayList <Student> lobj = new ArrayList<Student>();

        Student sobj1 = new Student(11, "Jayesh", 90.3f, "Mumbai");
        Student sobj2 = new Student(12, "Raj", 95.3f, "Pune");
        Student sobj3 = new Student(13, "Rahul", 80.3f, "Thane");
        Student sobj4 = new Student(14, "Sagar", 90.3f, "Pune");

        lobj.add(sobj1);
        lobj.add(sobj2);
        lobj.add(sobj3);
        lobj.add(sobj4);


        Iterator iobj = lobj.iterator();

        while(iobj.hasNext())
        {
            System.out.println(iobj.next());
        }

        lobj.clear();

    }
}

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public Student(int A, String B, Float C, String D)
    {
        this.Rno = A;
        this.Name = B;
        this.Marks = C;
        this.City = D;
    }

    @Override 
    public String toString()
    {
        return Rno + " | " + Name +" | "+ Marks+" | "+ City;
    }

}