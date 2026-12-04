
import java.util.HashSet;

class program434
{
    public static void main(String A[])
    {
       HashSet <Integer>hobj = new HashSet<Integer>();

       hobj.add(11);
       hobj.add(21);
       hobj.add(51);
       hobj.add(101);
       hobj.add(51);    // duplicate not added

       System.out.println(hobj);

    }
}