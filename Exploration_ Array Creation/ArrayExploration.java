public class ArrayExploration
{
    public static void main(String[] args)
    {
        // Creating an integer array with default values (0 for int)
        int[] numbers = {10, 20, 30};

        // Setting a new value using an index
        numbers[2] = 999;
        System.out.println(numbers[numbers.length - 1] == 999);
        

        // Accessing and printing values
        for (int i = 0; i < numbers.length; i++)
        {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
        
        System.out.println();
        // Creating a string array with explicit initialization
        
        double[] scores = {3.4, 9.1, 3.3, 4.2};
        
        System.out.println(scores[0] == 3.4);
        System.out.println(scores[1] == 9.1);
        System.out.println(scores[2] == 3.3);
        System.out.println(scores[3] == 4.2);
        
        for (int i = 0; i < scores.length; i++)
        {
            System.out.println("Index " + i + ": " + scores[i]);
        }
        
        System.out.println();
        
        // Setting values using indexes
        boolean[] statuses = new boolean[3]; 
        
        // Accessing and printing values
        statuses[1] = true;
        
        for (int i = 0; i < statuses.length; i++)
        {
            System.out.println("Index " + i + ": " + statuses[i]);
        }
    }
}