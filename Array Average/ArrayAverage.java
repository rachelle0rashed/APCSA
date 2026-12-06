public class ArrayAverage
{
    // Complete your static method, getAverage, here:
    
    public static double getAverage(int[] numbers)
    {
        int sum = 0;
    
        for(int num : numbers)
        {
            sum += num;
        }
        return (double)sum/numbers.length;
    }

}