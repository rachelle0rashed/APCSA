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
        
        //System.out.println("Result of Mystery Algorithm 1: " + EarningsAnalysis.calculateTotalEarnings(babysittingTotals));
        
        //System.out.println("Result of Mystery Algorithm 2: " + EarningsAnalysis.getEarningsOverAmount(babysittingTotals, 50.0));
        
        EarningsAnalysis.insertInOrder(babysittingTotals, 22.00);
        System.out.println("Result of Mystery Algorithm 3: " + babysittingTotals);
    }
}