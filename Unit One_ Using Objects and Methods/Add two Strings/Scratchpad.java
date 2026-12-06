/* This is the Scratchpad!
This file is not graded, but you can use it to test your code.

You can write and test your method in the Scratchpad, but make
sure to copy and paste it into the Unit Test file before checking
your answer. Remember to only copy and paste the method you want
to submit, not all of your tests.
*/

public class Scratchpad
{
    public static void main(String[] args)
    {
        String one = "3";
        String two = "6";
        
        System.out.print(sumStrings(one,two));
    }

    // Copy and paste your Unit Test method here
    
    public static int sumStrings(String one, String two)
    {
        int firstVal = Integer.parseInt(one);
    
        int secVal = Integer.parseInt(two);
    
        return firstVal + secVal;
    
    
    }
}