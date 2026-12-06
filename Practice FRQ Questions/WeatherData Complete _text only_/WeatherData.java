public class WeatherData
{
    
    // There may be instance variables, constructors, and methods that are not shown.
    
    
    /** Guaranteed not to be null and to contain only non-null entries */
    private ArrayList<Double> temperatures;
    
    /**
     * Creates an object containing the temperatures from
     * initialData
     */ 
    public WeatherData(ArrayList<Double> initialData)
    {
        temperatures = new ArrayList<Double>();
        
        for(Double temp : initialData)
        {
            temperatures.add(temp);
        }
    }

    /**
     * Cleans the data by removing from temperatures all values that are less than
     * lower and all values that are greater than upper, as described in part (a)
     */
    public void cleanData(double lower, double upper)
    { 
        /* to be implemented in part (a) */ 
    }

    /**
     * Returns the length of the longest heat wave found in temperatures, as described in 
     * part (b)
     * Precondition: There is at least one heat wave in temperatures based on threshold.
     */
    public int longestHeatWave(double threshold)
    { 
        /* to be implemented in part (b) */ 
    }

    
}
