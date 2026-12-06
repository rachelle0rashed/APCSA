import java.util.ArrayList;

public class EarningsAnalysis {

    public static double calculateTotalEarnings(ArrayList<Double> list)
    {
        double totalEarnings = 0;
        for (int i = 0; i < list.size(); i++)
        {
            totalEarnings += list.get(i);
        }
        return totalEarnings;
    }

    public static ArrayList<Double> getEarningsOverAmount(ArrayList<Double> list, double num)
    {
        ArrayList<Double> filteredList = new ArrayList<Double>();
        for (int i = 0; i < list.size(); i++)
        {
            if (list.get(i) > num)
            {
                filteredList.add(list.get(i));
            }
        }
        return filteredList;
    }
    
    public static void insertInOrder(ArrayList<Double> list, double num)
    {
        for (int i = 0; i < list.size() - 1; i++)
        {
            double currentValue = list.get(i);
            double nextValue = list.get(i + 1);
            
            if (num >= currentValue && num <= nextValue)
            {
                list.add(i + 1, num);
                return;
            }
        }
    }
}