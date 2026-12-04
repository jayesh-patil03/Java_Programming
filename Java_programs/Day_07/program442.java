
import java.util.HashMap;


class program442
{
    public static void main(String A[])
    {
        HashMap <Integer, String>hobj = new HashMap<Integer, String>();
        
        // keys always be unique,  value should be duplicate allowed
        hobj.put(11, "Amit");
        hobj.put(12, "Amit");   // duplicate value
        hobj.put(13, "Raj");
        hobj.put(14, "Viraj");
        hobj.put(13, "RajX");        // duplicate key - overwrite new value

        System.out.println(hobj);


    }
}