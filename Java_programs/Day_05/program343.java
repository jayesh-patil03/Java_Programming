import java.util.Scanner;

class program343
{
    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0;
        Scanner scanner = new Scanner(System.in);

        int ptr[] = null;           // int *ptr = NULL; --> in C/C++.

        System.out.println("Enter the Number of elements : ");
        iSize = scanner.nextInt();

        // ptr = (int *)malloc(sizeof(int) * iSize); --> in C.
        // ptr = new int[iSize]; --> in C++.

        // Step 1 : allocate the memory
        ptr = new int[iSize];   // --> java


        // Step 2 : use the memory
        System.out.println("Enter the elements : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }
        

        System.out.println("Elements of the array are : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            System.out.println(ptr[iCnt]);
        }

        // Step 3 : Deallocate the memory
        
    }
}
