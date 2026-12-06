import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class StudentNamesRunner
{
    public static void main(String[] args)
    {
        String[] students = new String[50];
        try
        {
            File file = new File("StudentNames.txt");
            Scanner input = new Scanner(file);
            int index = 0;
            
            while (input.hasNext())
            {
                String name = input.nextLine();
                students[index] = name;
                index++;
            }
            input.close();
        }
        catch (IOException e)
        {
            System.out.println("File not found: " + e.getMessage());
        }
        System.out.println("Searching for 'Maya':");
        mystery(students, "Maya");
        
        String textLetter = "M";
        int count = firstNameLetter(students, textLetter);
        System.out.println("Numer of students whoes first name starts with '" + textLetter + "': " + count);
    }
    
    public static void mystery(String[] arr, String name)
    {
        for (String item : arr)
        {
	        if (item != null && item.contains(name))
	        {
	            System.out.println(name);
	        }
	   
        }
    }
    public static int firstNameLetter(String[] arr, String letter)
    {   
        int count = 0;
        for(String name : arr)
        {
            if (name != null)
            {
                String firstLetter = name.substring(0,1);
                if (firstLetter.equals(letter))
                {
                    count++;
                }
            }
        }
        return count;
    }

}