import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class KaraokeRunner
{
   public static void main(String[] args) throws IOException
   {
        // Create a File object
        String[] songs = {"As It Was.txt", "End of Beginning.txt", "Shake it Off.txt"};
        
        // Create a Scanner object
        for(int i = 0; i < songs.length; i++)
        {
            File songFile = new File(songs[i]); 
            
            Scanner input = new Scanner(songFile);
            
            System.out.println("Now singing: " + songs[i]);
            
        
        
        
        // Use a while loop to access and print each line of the song
            while (input.hasNextLine())
            {
                System.out.println(input.nextLine());
            }
        
        
        
       
        
        // Close the Scanner object
            input.close();
        
        }
   }
}