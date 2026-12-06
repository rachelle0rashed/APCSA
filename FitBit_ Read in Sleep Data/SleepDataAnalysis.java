import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class SleepDataAnalysis
{
    public static void main(String[] args)
    {
        // write your code here
        
        try
        {
            File file = new File("ParticipantASleep.txt");
            Scanner input = new Scanner(file); 
            
            while (input.hasNextLine())
            {
                String line = input.nextLine();
                String[] parts = line.split("\t");
                
                String date = parts[0];
                double minutesAsleep = Double.parseDouble(parts[1]);
                
                double hoursAsleep = minutesAsleep / 60.0;
                
                System.out.println(date + ": slept " + hoursAsleep + "hours");
            }
            input.close();
        }
        catch (IOException e)
        {
            System.out.println("File not found:" + e.getMessage());
        }
    }
}