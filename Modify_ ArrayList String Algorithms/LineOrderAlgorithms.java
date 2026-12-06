import java.util.ArrayList;

public class LineOrderAlgorithms
{
    // Removes all instances of a specific student name from the list.
    // This is useful for removing a student from the line entirely.
    // If the student appears multiple times, each occurrence is removed.
    public static void removeStudent(ArrayList<String> list, String student)
    {
        for (int i = 0; i < list.size(); i++)
        {
            if (list.get(i).equals(student))
            {
                list.remove(i);
                i--; // Adjust the index so no elements are skipped after a removal
            }
        }
    }

    // Returns a new ArrayList with the order of students reversed.
    // The original list remains unchanged.
    // This could be useful if students need to line up in the opposite order.
    public static ArrayList<String> reverseOrder(ArrayList<String> list)
    {
        ArrayList<String> mysteryList = new ArrayList<String>();

        // Add elements from the end of the original list to the new list
        for (int i = list.size() - 1; i >= 0; i--)
        {
            mysteryList.add(list.get(i));
        }

        return mysteryList;
    }

    // Returns a new ArrayList where the last student is moved to the front,
    // and all other students shift one spot to the right.
    // This simulates one position of a right shift in line order.
    public static ArrayList<String> shiftRight(ArrayList<String> list)
    {
        ArrayList<String> newOrder = new ArrayList<String>();

        // Add all elements except the last one
        for (int i = 0; i < list.size() - 1; i++)
        {
            newOrder.add(list.get(i));
        }

        // Move the last student to the front of the new list
        newOrder.add(0, list.get(list.size() - 1));

        return newOrder;
    }

    // Write the shiftLeft method
    
    public static ArrayList<String> shiftLeft(ArrayList<String> list)
    {
        ArrayList<String> newOrder = new ArrayList<String>();
        
        for(int i = 1; i < list.size(); i++)
        {
            newOrder.add(list.get(i));
        }
        newOrder.add(list.get(0));
        return newOrder;
    }

    // Write the checkPairs method
    
    public static boolean checkPairs(String name1, String name2, ArrayList<String> list)
    {
        
        for(int i = 0; i < list.size()-1; i++)
        {
            String current = list.get(i);
            String next = list.get(i + 1);
            
            if((current.equals(name1) && next.equals(name2)) || (current.equals(name2) && next.equals(name1)))
            {
                return true;
            }
            
        }
        return false;
    }
    
}