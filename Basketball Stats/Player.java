public class Player
{
    // Instance variables: data for each individual player
    private String firstName;
    private String lastName;
    private Integer age;
    private Double pointsPerGame;
    private Double reboundsPerGame;
    
    // Static variables: shared across all Player objects
    
    private static double totalPoints = 0;
    private static int validPointCount = 0 ;
    private static String topScorer = "";
    private static double highestPPG = 0;
    
    
    
    
    // Constructor: builds a Player object and processes stats
    
    public Player(String firstName, String lastName, String age, String pointsPerGame, String reboundsPerGame)
    {
        this.firstName = firstName;
        this.lastName = lastName;
    
    

    // Complete recordStats method that updates shared stats
    // for all players:
    
    
        if (age.length() > 0)
        {
            this.age = Integer.parseInt(age);
        }
        else
        {
            this.age = null;
        }
        if (pointsPerGame.length() > 0)
        {
            this.pointsPerGame = Double.parseDouble(pointsPerGame);
        }
        else
        {
            this.pointsPerGame = null;
        }
        if (reboundsPerGame.length() > 0)
        {
            this.reboundsPerGame = Double.parseDouble(reboundsPerGame);
        }
        else
        {
            this.reboundsPerGame = null;
        }
    
        recordStats();

    }
    
    private void recordStats()
    {
        if(pointsPerGame != null)
        {
            totalPoints += pointsPerGame;
            validPointCount++;
            
            if(pointsPerGame > highestPPG)
            {
                highestPPG = pointsPerGame;
                topScorer = getFullName();
            }
        }
    }

    /// ~~ Getters for player data ~~ //
    
    public String getFullName()
    {
        return firstName + " " + lastName;
    }

    public Integer getAge()
    {
        return age;
    }

    public Double getPointsPerGame()
    {
        return pointsPerGame;
    }

    public Double getReboundsPerGame()
    {
        return reboundsPerGame;
    }

    /**
     * Prints out a player's information. If there is a missing
     * data point, then it prints "No Data" for that field.
     */ 
    public String toString()
    {
        String message = getFullName();

        if (getAge() != null)
        {
            message += ", Age: " + getAge();
        }
        else
        {
            message += ", Age: No Data";
        }

        if (getPointsPerGame() != null)
        {
            message += ", PPG: " + getPointsPerGame();
        }
        else
        {
            message += ", PPG: No Data";
        }

        if (getReboundsPerGame() != null)
        {
            message += ", RPG: " + getReboundsPerGame();
        }
        else
        {
            message += ", RPG: No Data";
        }

        return message;
    }


    // Static method to print summary stats for all players
    public static void printOverallStats()
    {
        System.out.println();

        // Calculate and print average PPG for all players
        if (validPointCount > 0)
        {
            double average = totalPoints / validPointCount;
            // Round to the 10th
            average = Math.round(average * 10) / 10.0;
            System.out.println("Average PPG (of " + validPointCount + " players): " + average);
        }
        else
        {
            System.out.println("Average PPG: No Data");
        }

        // Print the highest PPG among the players 
        if (highestPPG > 0)
        {
            System.out.println("Top Scorer: " + topScorer + " with " + highestPPG + " PPG");
        }
        else
        {
            System.out.println("Top Scorer: No Data");
        }
    }
}