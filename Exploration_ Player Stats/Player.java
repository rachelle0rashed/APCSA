public class Player 
{
    private static int totalPlayers = 0;
    private String username;
    private int highScore;
    private int level;
    private static int totalLevelUps = 0;

    // Constructor
    public Player(String name, int score, int startingLevel) 
    {
        username = name;
        highScore = score;
        level = startingLevel;

        totalPlayers++;
    }

    // Finds the highest-ranking player
    // Precondition: 3 Player objects have been initialized properly
    public static Player findTopPlayer(Player p1, Player p2, Player p3) 
    {
        if (p1.level > p2.level && p1.level > p3.level) 
        {
            return p1;
        } 
        else if (p2.level > p1.level && p2.level > p3.level) 
        {
            return p2;
        } 
        else if (p3.level > p1.level && p3.level > p2.level) 
        {
            return p3;
        } 
        else 
        {
            if (p1.highScore >= p2.highScore && p1.highScore >= p3.highScore) 
            {
                return p1;
            } 
            else if (p2.highScore >= p1.highScore && p2.highScore >= p3.highScore) 
            {
                return p2;
            } 
            else 
            {
                return p3;
            }
        }
    }
    
    public static int getTotalPlayers() 
    {
        return totalPlayers;
    }
    
    // Adds one to a player's score
    public void levelUp() 
    {
        level++;
        totalLevelUps++;
    }

    // Updates a player's score based on whether newScore > highScore
    // Precondition: newScore must be greater than 0
    public void updateScore(int newScore) 
    {
        if (newScore > highScore) 
        {
            highScore = newScore;
        }
    }

    // Accessor and Mutator Methods
    
    public static int getTotalLevelUps()
    {
        return totalLevelUps;
    }
    
    public String getUsername() 
    {
        return username;
    }

    public int getHighScore() 
    {
        return highScore;
    }

    public int getLevel() 
    {
        return level;
    }

    public void setUsername(String name) 
    {
        username = name;
    }

    // toString Method
    public String toString() 
    {
        return "Player: " + username + ", Level: " + level + ", High Score: " + highScore;
    }
}