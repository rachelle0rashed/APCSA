import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class PlayerRunner
{
    public static void main(String[] args)
    {
        // Create variables for players array
        String[] players = new String[30];
        
        
        // Add a try-catch block and read the Players.txt file into your program
        try
        {
            File file = new File("Players.txt");
            Scanner input = new Scanner(file);
            int index = 0;
            
            while(input.hasNextLine())
            {
                String line = input.nextLine();
                players[index] = line;
                index++;
            }
            input.close();
            
            
            
        }
        catch (IOException e)
        {
            System.out.println("File not found: " + e.getMessage());
            
        }
        
        
        
        // Call the countryNumPlayers method
        System.out.println("Players from Argentina: ");
        int argentinaCount = countryNumPlayers(players, "Argentina");
        System.out.println("Total players from Argentina: " + argentinaCount);
        
        System.out.println("Players from Brazil: ");
        int brazilCount = countryNumPlayers(players, "Brazil");
        System.out.println("Total players from Argentina: " + brazilCount);
        
    }
    
    // Write your countryNumPlayers method here!
    public static int countryNumPlayers(String[] arr, String country)
    {
        int count = 0;
        for (String player : arr)
        {
            if (player != null && player.endsWith(country))
            {
                System.out.println(player);
                count++;
            }
        }
        return count;
    }
    
}