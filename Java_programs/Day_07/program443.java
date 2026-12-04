
import java.util.Hashtable;


class program443
{
    public static void main(String A[])
    {
        // synchronised
        Hashtable <Integer, String>hobj = new Hashtable<Integer, String>();
        
        // keys always be unique,  value should be duplicate allowed
        hobj.put(11, "Amit");
        hobj.put(12, "Sagar");
        hobj.put(13, "Rohit");
        hobj.put(14, "Pooja");

        System.out.println(hobj);


    }
}