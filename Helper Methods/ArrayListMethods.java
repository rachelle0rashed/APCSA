import java.util.ArrayList;

public class ArrayListMethods
{
    // Prints each value on its own line
    public static void print(ArrayList<Double> nums)
    {
        // Your code goes here
        for (Double num : nums)
        {
            System.out.println(num);
        }
        
    }

    // Condenses the ArrayList by combining every pair of values
    public static void condense(ArrayList<Double> nums)
    {
        // Your code goes here
        for (int i = 0; i < nums.size() - 1; i++)
        {
            double product = nums.get(i) * nums.get(i + 1);
            nums.set(i, product);
            nums.remove(i+1);
        }
        
    }

    // Duplicates all values in the ArrayList
    public static void duplicate(ArrayList<Double> nums)
    {
        // Your code goes here
        int originalSize = nums.size();
        for (int i = 0; i < originalSize; i++)
        {
            nums.add(nums.get(i));
        }
        
    }
}