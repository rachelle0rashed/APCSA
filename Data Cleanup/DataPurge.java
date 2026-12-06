import java.util.ArrayList;

public class DataPurge
{
    // Removes duplicate names from the list.
    // Prints the names that were removed as duplicates.
    public static void removeDuplicates(ArrayList<String> members)
    {
        for (int i = 0; i < members.size(); i++)
        {
            for (int j = i + 1; j < members.size(); j++)
            {
                if (members.get(i).equals(members.get(j)))
                {
                    System.out.println("Duplicate " + members.get(j) + " removed");
                    members.remove(j);
                    j--;
                }
            }
        }
        
    }

    // Removes all entries that contain the target name (full match).
    // Prints the names that were removed.
    public static void removeName(ArrayList<String> members, String name)
    {
        for (int i = 0; i < members.size(); i++)
        {
            if (members.get(i).equals(name))
            {
                System.out.println("Removing " + members.get(i));
                members.remove(i);
                i--;
            }
        }
    }

    // Returns true if all names in the list are correctly formatted.
    // A correctly formatted name contains a first and last name separated by a space.
    // Both the first and last names must start with an uppercase letter.
    public static boolean correctlyFormatted(ArrayList<String> members)
    {
        for(String fullName : members)
        {
            if (fullName.contains(" "))
            {
                String[] parts = fullName.split(" ");
                String firstInitial = parts[0].substring(0,1);
                String lastInitial = parts[1].substring(0,1);
        
                if (firstInitial.equals(firstInitial.toUpperCase()) && lastInitial.equals(lastInitial.toUpperCase()) && fullName.contains(" "))
                {
                    continue;
                }
                else return false;
            }
            else return false;
        }
        return true;
    }
}