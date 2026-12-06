import java.util.ArrayList;

public class LineOrderAlgorithms {

    public static void removeStudent(ArrayList<String> list, String studentName)
    {
        for (int i = 0; i < list.size(); i++)
        {
            if (list.get(i).equals(studentName))
            {
                list.remove(i);
                i--;
            }
        }
    }
    
    public static ArrayList<String> reverseList(ArrayList<String> list)
    {
        ArrayList<String> reversedList = new ArrayList<String>();
        
        for (int i = list.size() - 1; i >= 0; i--)
        {
            reversedList.add(list.get(i));
        }
        return reversedList;
    }

    public static ArrayList<String> moveLastToFront(ArrayList<String> list)
    {
        ArrayList<String> newLineOrder = new ArrayList<String>();
        
        for (int i = 0; i < list.size() -1 ; i++)
        {
            newLineOrder.add(list.get(i));
        }
        
        String lastStudent = list.get(list.size()-1);
        newLineOrder.add(0, lastStudent);
        
        return newLineOrder;
    }
}