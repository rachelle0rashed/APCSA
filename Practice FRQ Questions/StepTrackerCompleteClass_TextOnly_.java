public class StepTracker
{   
    //instance vars
    private int activeDays; 
    private int totalSteps
    private int minSteps; 
    private int numDays;
    
    //constructor takes minimum steps
    public StepTracker(int minimum)
    {
        activeDays = 0;
        totalSteps = 0;
        minSteps = minimum;
        numDays = 0;
    }
    // addDailySteps: records new day step
    public void addDailySteps(int steps)
    {
        totalSteps += steps;
        numDays++;
        if (steps >= minSteps)
        {
            activeDays++;
        }
    }
    // return active days
    public int activeDays()
    {
        return activeDays;
    }
    //average
    public double averageSteps()
    {
        if(numDays == 0) 
        {
            return 0.0;
        }
        return (double) totalSteps / numDays;
    }
    

}