import java.util.ArrayList;

public class BabyThermometer
{
    // Instance variable: stores a list of recorded temperature readings (in Fahrenheit)
    private ArrayList<Double> temperatures;

    // Constructor: initializes the temperatures list
    public BabyThermometer()
    {
        temperatures = new ArrayList<Double>();
    }

    // Adds a temperature to the list only if it is within a realistic human range.
    public void addTemperature(Double temp)
    {
        // Write your code here
        
        if (temp >= 95.0 && temp <= 105.0)
        {
            temperatures.add(temp); 
            System.out.println("Adding temperature: " + temp + "°F");
        }
        else
        {
            System.out.println(temp + "°F is outside vaild range and was not added.");
        }
            
        
    }

    // Removes the most recent temperature from the list and prints what was removed.
    public void removeLastTemperature()
    {
        // Write your code here
        if (!temperatures.isEmpty())
        {
            Double removed = temperatures.remove(temperatures.size() - 1); 
            System.out.println("Removed temperature: " + removed + "°F");
        }
        else
        {
            System.out.println("No temperature recorded to remove.");
        }
        
    }

    // Replaces the most recent temperature with a new one if the new temperature is valid.
    public void replaceLastTemperature(Double newTemp)
    {
        // Write your code here
        if (temperatures.isEmpty())
        {
            System.out.println("No temperature recorded to replace.");
        }
        else if (newTemp >= 95.0 && newTemp <= 105.0)
        {
            temperatures.set(temperatures.size() - 1, newTemp);
            System.out.println("Replacing last temperature with: " + newTemp + "°F");
        }
        else
        {
            System.out.println(newTemp + "°F is outside valid range and was not used.");
        }
        
    }

    // Returns the most recent temperature from the list.
    public Double getMostRecentTemperature()
    {
        // Write your code here
        if (temperatures.isEmpty())
        {

            System.out.println("No temperature recorded.");
            return 0.0;
        }
        else
        {
            return temperatures.get(temperatures.size() - 1);
        }
        
        
    }

    // Returns the total number of temperatures recorded in the list.
    public int getTemperatureCount()
    {
        // Write your code here
        return temperatures.size();
        
    }
    
    // Returns a string with all temperatures to be printed
    public String toString()
    {
        String temps = "";
        for (Double t : temperatures)
        {
            temps += t + "°F\n";
        }
        return "\nRecorded Temperatures:\n" + temps;
    }
}