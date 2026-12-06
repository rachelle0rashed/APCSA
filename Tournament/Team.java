public class Team
{
    // Class Variables
    private static int totalTeams = 0;
    private static final int MIN_TEAMS = 6;
    
    
    // Instance Variables
    private String name;
    
    // Constructor
    public Team(String teamName)
    {
        name = teamName;
        totalTeams++;
    }
    
    
    // Class Methods
    public static boolean tournamentReady()
    {
        return totalTeams >= MIN_TEAMS;
    }
    public static int getTotalTeams()
    {
        return totalTeams;
    }
    
    
    // Instance Methods
    public String getName()
    {
        return name;
        
    }
    
    
}