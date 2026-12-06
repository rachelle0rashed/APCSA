public class BeeColonyRunner
{
    public static void main(String[] args)
    {
        // Creating Bee Colonies
        BeeColony colony1 = new BeeColony("Sunflower Hive", 5000); // Ideal colony
        BeeColony colony2 = new BeeColony("Golden Meadow", 3500); // Smaller colony

        // Printing colony details 
        System.out.println(colony1);
        System.out.println(colony2);

        // Produce honey
        colony1.produceHoney();
        colony2.produceHoney();
        System.out.println();

        // Add your tester code here:
        
        System.out.println("Total Colonies Created: " + BeeColony.getTotalColonies());
        
        System.out.println(BeeColony.compareColonies(colony1, colony2));
        
        System.out.println("Total Honey Produced Across All Colonies:" +
                                BeeColony.getTotalHoneyProduced() + "honeycombs"); 
        
        
        
        
        
        
    }
}