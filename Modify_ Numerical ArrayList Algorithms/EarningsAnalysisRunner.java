import java.util.ArrayList;

public class EarningsAnalysisRunner
{
    public static void main(String[] args)
    {
        ArrayList<Double> babysittingTotals = new ArrayList<Double>();
        
        // Adds to babysittingTotals
        babysittingTotals.add(15.50);
        babysittingTotals.add(19.00);
        babysittingTotals.add(23.00);
        babysittingTotals.add(25.00);
        babysittingTotals.add(32.50);
        babysittingTotals.add(40.00);
        babysittingTotals.add(55.50);
        babysittingTotals.add(70.50);
        
        System.out.println("Original List of Earnings: ");
        System.out.println(babysittingTotals);
        
        //Test your findAverage method: 
        System.out.println("Average earnings: " + EarningsAnalysis.findAverage(babysittingTotals));
        
        //Test your greaterThanNum method
        double total = 50.00;
        System.out.println("Number of babysitting jobs earning above " + total + ": " + EarningsAnalysis.greaterThanNum(babysittingTotals, total));
        
        
        //Test your insertInOrder method
        EarningsAnalysis.insertInOrder(babysittingTotals, 12.00);
        System.out.println("Updated babysitting earnings data: " + babysittingTotals);
    }
}