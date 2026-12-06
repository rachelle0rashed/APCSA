public class KiloDistance
{
    // Instance variables
    private double kilometers;
    
    // Constructor
    public KiloDistance(double kilo)
    {
        kilometers = kilo;
        
    }
    

    // Define the setter method, setKilometers
    public void setKilometers(double kilo)
    {
        kilometers = kilo;
            
    }



    // Define the getter method, getKilometers

    public double getKilometers()
    {
         return kilometers;
            
    }


    // Define the conversion methods
    
    public double toMiles()
    {
         return kilometers / 1.609;
            
    }
    
    public double toYards()
    {
         return kilometers * 1094;
            
    }
    public double toLeagues()
    {
         return kilometers / 4.828;
            
    }
    
    public double toMeters()
    {
         return kilometers * 1000;
            
    }
    
    
    
    
    // Determine printed output of object
    public String toString()
    {
        return "Distance in kilometers: " + kilometers + " km";
    }
}