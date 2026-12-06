public class RetailAnalysis 
{
    private int[][] sales;

    // Constructor to initialize the sales data array
    public RetailAnalysis(int[][] salesData) 
    {
        // Assign the actual data array to the instance variable
        sales = salesData;
    }

    // This method checks to see if there is any missing data (values
    // of 0) in the 2D array. Returns true if there is at least one
    // 0 in the dataset.
    public boolean hasMissingData()
    {
        // Complete this method
        for (int r = 0; r < sales.length; r++)
        {
            for (int c = 0; c < sales[r].length;c++)
            {
                if (sales[r][c] == 0)
                {
                    return true;
                }
            }
        }
        return false;
    }

    // This method calculates the average daily sales for a given product
    public double averageSalesForProduct(int productIndex)
    {
        // Complete this method
        
        double total = 0; 
        for (int r = 0; r < sales.length; r++)
        {
            total += sales[r][productIndex];
        }
        return total / sales.length;
    }
    
    // Feel free to copy in methods from part 1 to include all
    // of the retail analysis methods:
    
    
}