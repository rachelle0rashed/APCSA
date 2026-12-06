public class RetailAnalysis 
{
    private int[][] sales;

    // Constructor to initialize the sales data array
    public RetailAnalysis(int[][] salesData) 
    {
        // Assign the actual data array to the instance variable
        sales = salesData;
    }

    public int maxSalesForProduct(int productIndex) 
    {
        int maxSales = sales[0][productIndex];

        for (int dayIndex = 1; dayIndex < sales.length; dayIndex++) 
        {
            if (sales[dayIndex][productIndex] > maxSales) 
            {
                maxSales = sales[dayIndex][productIndex];
            }
        }
        return maxSales;
    }

    public int getTotalSalesForDay(int dayIndex) 
    {
        int totalSales = 0;

        for (int productIndex = 0; productIndex < sales[dayIndex].length; productIndex++) 
        {
            totalSales += sales[dayIndex][productIndex];
        }
        return totalSales;
    }

    public void printDaysBelowSalesThresholdPerProduct(int salesThreshold)
    {
        int[] daysBelowThreshold = new int[sales[0].length];

        for (int dayIndex = 0; dayIndex < sales.length; dayIndex++)
        {
            for (int productIndex = 0; productIndex < sales[0].length; productIndex++)
            {
                if (sales[dayIndex][productIndex] < salesThreshold)
                {
                    daysBelowThreshold[productIndex]++;
                }
            }
        }

        for (int item : daysBelowThreshold)
        {
            System.out.print(item + " ");
        }
    }
}