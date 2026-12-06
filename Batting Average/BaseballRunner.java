public class BaseballRunner
{
    public static void main(String[] args)
    {
        // Create object with new constructor

        BaseballPlayer griffey = new BaseballPlayer("Ken Griffey Jr.", 2781, 9801);

        // Print out player's batting average
        
        System.out.println(griffey); 
        System.out.println("Batting Average: " + griffey.battingAverage());
        
    }
}