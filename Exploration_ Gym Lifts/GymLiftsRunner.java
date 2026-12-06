public class GymLiftsRunner
{
    public static void main(String[] args)
    {
        // Create one gymlifts object with values for each lift
        GymLifts weights = new GymLifts(183, 90, 220);
        
        // Calling printSquatVolumeWorkout with Double object
        Double percent = null;
        weights.printSquatVolumeWorkout(percent);
        
        // Calling printSquatVolumeWorkout with primitive
        double lightPercent = 0.50;
        weights.printSquatVolumeWorkout(lightPercent);
        
        // Calling setBench with Double object
        double newBench = 100;
        weights.setBench(newBench);
        
        // Autoboxing primitive into Double object
        Double newMax = newBench + 5;
        weights.setBench(newMax);
        
        // Calling computePlateWeight with Integer object
        Integer totalWeight = 180;
        System.out.println("\nWeight to add to each side of the barbell: " 
            + weights.computePlateWeight(totalWeight) + " lbs");
    }
}