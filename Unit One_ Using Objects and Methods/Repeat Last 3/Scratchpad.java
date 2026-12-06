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
        System.out.print(repeatThree("jazz"));
    }

    public static String repeatThree(String word)
    {
        String lastThree = word.substring(word.length() - 3);
        
        return word + lastThree + lastThree;
    }
}