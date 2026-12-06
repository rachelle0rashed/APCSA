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
        System.out.println(digitOfPi(0));
    }

    // Copy and paste your Unit Test method here
    
    public static int digitOfPi(int digit)
    {
        String piString = String.valueOf(Math.PI);
   
        if(digit<0)
        {
            System.out.println("Digit must be non-negative.");
       
        }
   
        int dotIndex = piString.indexOf('.');
   
        if (digit == 0)
        {
            return piString.charAt(0) - '0';
        }
   
        int targetIndex = dotIndex + digit;
   
   
   
        return piString.charAt(targetIndex) - '0';
    }
}