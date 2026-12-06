public class Art 
{
    private String[][] artArray;

    public Art(String[][] art)
    {
        // Allocate space for the instance variable
        artArray = new String[art.length][art[0].length];

        // Copy in art's values. This prevents the Art class
        // from making changes to the original art array
        for (int row = 0; row < art.length; row++)
        {
            for (int col = 0; col < art[0].length; col++)
            {
                artArray[row][col] = art[row][col];
            }
        }
    }

    // Create flipHorizontally() method here:
    
    public void flipHorizontally()
    {
        for (int row = 0; row < artArray.length; row++)
        {
            for (int col = 0; col < artArray[0].length/2; col++)
            {
                int oppositeCol = artArray[row].length - 1 - col;
                
                String temp = artArray[row][col];
                
                artArray[row][col] = artArray[row][oppositeCol];
                artArray[row][oppositeCol] = temp;
            }
        }
    }
    
    
    
    // Method to return the 2D array as a String
    public String toString()
    {
        String result = "";
        for (String[] row : artArray) 
        {
            for (String symbol : row) 
            {
                result += symbol;
            }
            result += "\n"; // Move to the next line after each row
        }
        return result;
    }
}