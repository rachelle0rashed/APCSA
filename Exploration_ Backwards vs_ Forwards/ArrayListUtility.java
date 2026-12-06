import java.util.ArrayList;

public class ArrayListUtility
{
    // Initializes the ArrayList with set items
    public static void initialize(ArrayList<String> list)
    {
        // Remove all elements from the ArrayList, if any
        list.clear();
        
        // Add new items
        list.add("gummy worm");
        list.add("gummy worm");
        list.add("pickle chip");
        list.add("pickle chip");
        list.add("rainbow pretzel");
        list.add("rainbow pretzel");
        list.add("rainbow pretzel");
        list.add("choco donut");
        list.add("pickle chip");
        list.add("pickle chip");
        list.add("gummy worm");
    }

    // Removes elements from the list using a forward loop
    // This method may skip elements due to shifting indexes
    public static void removeForward(ArrayList<String> list, String target)
    {
        for (int i = 0; i < list.size(); i++)
        {
            if (list.get(i).equals(target))
            {
                list.remove(i);
                i--;
            }
            //After the item is removed from the list then the size of the index is 
            //one less then what is original was and it will cause a 
        }
    }

    // Removes elements from the list using a backward loop
    // This method avoids skipping elements by starting from the end
    public static void removeBackward(ArrayList<String> list, String target)
    {
        for (int i = list.size() - 1; i >= 0; i--)
        {
            if (list.get(i).equals(target))
            {
                list.remove(i);
            }
        }
    }

    // Prints out each item in the list
    public static void printList(ArrayList<String> list)
    {
        for (String item : list)
        {
            System.out.println(item);
        }
        System.out.println();
    }
}