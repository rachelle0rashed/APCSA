public class BeeColony
{
    // Class Variables
    private static final int OPTIMAL_WORKERS = 5000;
    
    // Add additional class variables:
    private static int totalColonies = 0;
    private static double totalHoneyProduced = 0.0;
    
    

    // Instance Variables
    private String colonyName;
    private int workerBees;
    private double efficiency;

    // Constructor
    public BeeColony(String name, int workers) 
    {
        colonyName = name;
        workerBees = workers;
        efficiency = Math.min((double) workerBees / OPTIMAL_WORKERS, 1.0); // Ensures max efficiency is 1.0
        
        // Increase colony count:
        totalColonies++;
        
    }

    // Create class methods here:
    
    public static int getTotalColonies()
    {
        return totalColonies;
    }
    public static double getTotalHoneyProduced()
    {
        return totalHoneyProduced;
    }
    
    
    public static String compareColonies(BeeColony c1, BeeColony c2)
    {
        double h1 = c1.calculateHoneyProduction();
        double h2 = c2.calculateHoneyProduction();
        
        if (h1 > h2)
        {
            return c1.getColonyName() + "produces more honey. ";
        }
        else if (h2 > h1)
        {
            return c2.getColonyName() + "produces more honey. ";
        }
        else
        {
            return "Both colonies produce the same amount of honey.";
        }
    }

   

    // ~~ Instance Methods ~~ //

    // Returns the production capability of the colony
    public double calculateHoneyProduction()
    {
        return workerBees * efficiency * 2;
    }
    
    // Produces honey and adds to total
    public void produceHoney()
    {
        totalHoneyProduced += calculateHoneyProduction();
        System.out.println(totalHoneyProduced + " combs of honey have been produced.");
    }

    // Returns colony name
    public String getColonyName() 
    {
        return colonyName;
    }

    // Returns number of workers in colony
    public int getWorkerBees() 
    {
        return workerBees;
    }

    // Returns colony efficiency
    public double getEfficiency() 
    {
        return efficiency;
    }

    // toString Method
    public String toString() 
    {
        return "Colony Name: " + colonyName + "\n" +
               "Worker Bees: " + workerBees + "\n" +
               "Efficiency: " + (efficiency * 100) + "%\n" +
               "Estimated Honey Production: " + calculateHoneyProduction() + " honeycombs\n";
    }
}