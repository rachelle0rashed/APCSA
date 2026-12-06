//Copy and paste your code from the previous exercise
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class SleepDataAnalysis
{
    public static void main(String[] args)
    {
        // write your code here
        double[] amountSleep = new double[25];
        int index = 0;
        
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
                
                System.out.println(date + ": slept " + hoursAsleep + " hours");
                
                amountSleep[index] = hoursAsleep;
                index++;
            }
            input.close();
        }
        catch (IOException e)
        {
            System.out.println("File not found:" + e.getMessage());
        }
        
        double averageSleep = findAverageSleep(amountSleep);
        
        boolean enough = isEnoughSleep(averageSleep);
        
        System.out.println("Participant A's average sleep: " + averageSleep + " hours");
        System.out.println("Getting recommended amount of sleep? " + enough);
    }
    
    public static double findAverageSleep(double[] arr)
    {
        double total = 0;
        int count = 0; 
        for (double value : arr)
        {
            if (value > 0)
            {
                total += value;
                count++;
            }
        }
        return total/count;
    }
    public static boolean isEnoughSleep(double average)
    {
        return average >= 7.0;
    }
}