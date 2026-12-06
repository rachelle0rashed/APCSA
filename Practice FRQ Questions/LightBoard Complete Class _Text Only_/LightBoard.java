public class LightBoard
{
    private boolean[][] lights;

    /** Constructs a LightBoard object having numRows rows and numCols columns.
    * Precondition: numRows > 0, numCols > 0
    * Postcondition: each light has a 40% probability of being set to on.
    */
    public LightBoard(int numRows, int numCols)
    {
        //Implement part a.
        
        lights = new boolean[numRows][numCols];
        for(int r = 0; r < numRows; r++)
        {
            for(int c = 0; c < numCols; c++)
            {
                
                //Math.randon return random value from 0.0 to 1.0
                lights[r][c] = Math.random() < 0.4;
            }
        }
        
    }
    
    /** Evaluates a light in row index row and column index col and returns a status
    * as described in part (b).
    * Precondition: row and col are valid indexes in lights. */
    public boolean evaluateLight(int row, int col)
    {
        //Implement part b.
        
        int countOn = 0; 
        
        
        // count how many lights in that specific column and on
        for(int r = 0; r < lights.length; r++)
        {
            if(lights[r][col])
            {
                countOn++;
            }
        }
       
       // If the light is on, return false if the number of lights in its 
       //column that are on is even, including the current light.
       if(lights[row][col])
       {
           if(countOn % 2 == 0)
           {
               return false;
           }
       }
       
       
       //If the light is off, return true if the number of
       //lights in its column that are on is divisible by three.
       else
       {
           if(countOn % 3 == 0)
           {
               return true;
           }
       }
       //otherwise return lights current status
       return lights[row][col];
    }
}