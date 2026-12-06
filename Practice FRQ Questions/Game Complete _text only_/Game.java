public class Game
{
	private Level levelOne;
	private Level levelTwo;
	private Level levelThree;

	/** Postcondition: All instance variables have 
	 * been initialized.  
	 */
	public Game()
	{   /* implementation not shown  */  }

	/** Returns true if this game is a bonus game 
	 * and returns false otherwise  
	 */
	public boolean isBonus()
	{   /* implementation not shown  */  }

	/** Simulates the play of this Game (consisting of
	 *  three levels) and updates all relevant game data
	 */
	public void play()
	{   /* implementation not shown  */  }

	/** Returns the score earned in the most recently 
	 * played game, as described in part (a)  
	 */
	public int getScore()
	{    
	    int score = 0; 
	    
	    if(level1.goalReached())
	    {
	        score += level1.getPoints;
	        
	        if(level2.goalReached())
	        {
	            score += level2.getPoints;
	            if(level3.goalReached())
	            {
	                score += level3.getPoints;
                }
	        }        
        }
        if(isBonus())
        {
            score *= 3;
        }
        return score;
	    
	}

	/** Simulates the play of num games and returns the
	 * highest score earned as described in part (b)
	 * Precondition: num > 0
	 */
	public int playManyTimes(int num)
	{    
	    int maxScore = 0; 
	    
	    for(int i = 1; i <= num; i++)
	    {
	        play(); 
	        int currentScore = getScore(); 
	        
	        if (maxScore < currentScore)
	        {
	            maxScore = currentScore;
	        }
	        else 
	        {
	            maxScore = maxScore;
	        }
	    }
	    return maxScore; 
	}

	// There may be instance variables, constructors, 
	// and methods that are not shown.
}