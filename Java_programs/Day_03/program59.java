
import java.util.Scanner;

public class program59
{

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;


        Iteration iteration = new Iteration();

        System.out.println("Enter the Frequency : ");
        iValue = scanner.nextInt();

        iteration.display(iValue); 
    }
}

class Iteration
{
    public void display(int iNo)
    {
        int iCnt = 0;

        // Input Updater
        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.println("jay Ganesh...");
        }
    }
}