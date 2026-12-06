public class GymLifts
{
    private double maxSquat;
    private double maxBench;
    private double maxDeadlift;
    
    public GymLifts(double squat, double bench, double deadlift)
    {
        maxSquat = squat;
        maxBench = bench;
        maxDeadlift = deadlift;
    }
    
    /**
     * Prints a squat volume workout based on a given percentage of maxSquat.
     * The workout consists of 6 sets of 3 reps at the calculated weight.
     * The weight is rounded to two decimal places.
     */
    public void printSquatVolumeWorkout(Double percentage)
    {
        if (percentage != null)
        {   
            double weight = ((int)(maxSquat * percentage * 100)) / 100.0;
            System.out.println("Squats: 6 sets x 3 reps at " + weight + " lbs");
        }
        
        else{
            System.out.println("Error: No percentage provided!");
        }
    }
    
    /**
     * Computes how much weight needs to be added to each side of a standard
     * 45 lb barbell. Uses integer division to ensure proper calculation.
     */
    public int computePlateWeight(Integer weight)
    {
        return (weight - 45) / 2;
    }
    
    /** 
     * Set the value of maxBench to the new value newMax
     */
    public void setBench(double newMax)
    {
        maxBench = newMax;
    }
}