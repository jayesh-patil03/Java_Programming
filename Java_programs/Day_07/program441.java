
import java.util.HashMap;


class program441
{
    public static void main(String A[])
    {
        // non synchronised - multiple thread can access same method - can cuase error sometime
        HashMap <Integer, String>hobj = new HashMap<Integer, String>();
        
        // keys always be unique,  value should be duplicate allowed
        hobj.put(11, "Amit");
        hobj.put(12, "Pooja");
        hobj.put(13, "Raj");
        hobj.put(14, "Viraj");
        hobj.put(13, "Raj");        // duplicate key

        System.out.println(hobj);


    }
}