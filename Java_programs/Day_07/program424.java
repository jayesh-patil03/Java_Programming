
import java.util.Vector;

class program424
{
    public static void main(String A[])
    {
        // synchronised(Thread safe)
        Vector <Integer> vobj = new Vector<Integer>();

        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);

        System.out.println(vobj);

        vobj.add(2,75);  // 2 is index, 75 is value

        System.out.println(vobj);

        vobj.remove(2); // 2 is index

        System.out.println(vobj);


    }
}