public class BaseballPlayer
{
    private int hits;
    private int atBats;
    private String name;
    
    // Add constructor here
    
    public BaseballPlayer(String playerName, int playerHits, int playerAtBats)
    {
        name = playerName;
        hits = playerHits;
        atBats = playerAtBats;
    }
    
    public double battingAverage()
    {
        return hits / (double) atBats;
    }
    
    public String toString()
    {
        return name + ": " + hits + "/" + atBats;
    }
}