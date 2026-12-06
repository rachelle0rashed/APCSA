public class Sum
{
    public static void main(String[] args)
    {
        int[][] array = {{4, 4, 5, 6, 3, 1},
                        {14, 2, 5, 4, 8, 2},
                        {45, 12, 13, 5, 2, 1}};
                        
        // Print out sum of 3rd row
        int rowSum = sumRow(array, 2);
        System.out.print("The sum of the 3rd row is  " + rowSum);
        
        int totalSum = sum2DArray(array);
        System.out.print("The sum of the 2D array's elements is  " + totalSum);
        
        
        // Print out sum of all elements
        
        
    }
    
    // Returns the sum of a row in the 2D array
    public static int sumRow(int[][] array, int row)
    {
        // Complete this method
        
        int sum = 0; 
        for (int i = 0; i < array[row].length; i++)
        {
            sum += array[row][i];
        }
        return sum;
    }
    
    // Returns the sum of all elements in array
    public static int sum2DArray(int[][] array)
    {
        // Complete this method
        int total = 0;
        for(int row = 0; row < array.length; row++)
        {
            for (int col = 0; col < array[row].length; col++)
            {
                total += array[row][col];
            }
        }
        return total;
    }
}