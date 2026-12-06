import java.util.Scanner;

public class FruitSearch
{
    public static void main(String[] args)
    {
        String[] fruits = {"Lemon", "Apple", "Apricot", "Guava", "Fig", "Mango"};

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a fruit to search for: ");
        String userFruit = input.nextLine();
        
        boolean found = findFruit(fruits, userFruit);
        
        if (found)
        {
            System.out.println(userFruit + " is in the list!");
            
        }
        else
        {
            System.out.println(userFruit + " is NOT in the list!");
        }
        input.close();
            
    
    }
    
    public static boolean findFruit(String[] list, String fruit)
    {
        // Complete this method
        for (String item : list)
        {
            if (item.equalsIgnoreCase(fruit))
            {
                return true;
            }
        }
        return false;


    }
}