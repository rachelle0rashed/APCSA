public class Location
// One square on the board
{
    //intance vars
    
    private boolean hasShip; //is there a ship on this square?
    private int status; //has this square been guessed? and was it a hit or miss?
    
    public static final int UNGUESSED = 0;
    public static final int HIT = 1;
    public static final int MISSED = 2;


    // Location constructor. 
    public Location()
    {
        this.hasShip = false;
        this.status = UNGUESSED; 
        
        // when you create a new square
            //there is NO shp on it
            // it has NOT been guessed
    }

    // Was this Location a hit?
    public boolean checkHit()
    {
        return status == HIT;
        //If the square was hit return true
    }

    // Was this location a miss?
    public boolean checkMiss()
    {
        return status == MISSED;
         //If the square was missed return true
    }

    // Was this location unguessed?
    public boolean isUnguessed()
    {
        return status == UNGUESSED;
        //If the square was not guessed yet return true
        
        
        
    //Basically questions for the square
    }

    // Mark this location a hit.
    public void markHit()
    {
        status = HIT;
         //if the player guess the ship is at that position correcty 
         //the square status change to hit
    }

    // Mark this location a miss.
    public void markMiss()
    {
        status = MISSED;
         //if the player miss the ship is at that position and get is wrong
         //the square status change to miss
    }
    
    // Return whether or not this location has a ship.
    public boolean hasShip()
    {
        return hasShip;
        //"Does "(...,...) have the ship
    }

    // Set the value of whether this location has a ship.
    public void setShip(boolean val)
    {
        this.hasShip = hasShip;
    }

    // Set the status of this Location.
    public void setStatus(int status)
    {
        this.status = status;
    }

    // Get the status of this Location.
    public int getStatus()
    {
        return status; 
    }
}