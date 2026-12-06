public class Ship
{   
    //instance vars 
    private int row = -1; //row ship is at
    private int col = -1; // col location is at
    private int length= -1;  // how long the ship is
    private int direction = -1; // vertical ship or horizontal ship?
    
    
    
    private static final int UNSET = -1;
    private static final int HORIZONTAL = 0;
    private static final int VERTICAL = 1;
    
    // Constructor. Create a ship and set the length.
    public Ship(int length)
    {
        //"When I create a ship, I must tell it how long it is."
        this.length = length;
    }

    // Has the location been initialized
    public boolean isLocationSet()
    {
        //"Has someone placed the ship on the board yet?"
        if(row != -1 && col != -1)
        {
            return true;
            //"Yes!"
        }
        return false;
        //"Nope"
    }

    // Has the direction been initialized

    public boolean isDirectionSet()
    {
        //"does the ship got a direction (hor/ver) its faced at?"
        if(direction != -1)
        {
            return true; 
            //"Yes sir/maam!"
        }
        return false;
        //"No sir/maam!"
    }
    // Set the location of the ship 
    public void setLocation(int row, int col)
    {
        //"The ship start at this row and col"
        this.row = row;
        this.col = col;
    }
    
    // Set the direction of the ship
    public void setDirection(int direction)
    {
        //"Tells the ship which way to face. "
        this.direction = direction;
    }

    // Getter for the row value
    public int getRow()
    {
        return row; 
        //"Hey ship, what row are you starting on?"
    }

    // Getter for the column value
    public int getCol()
    {
        return col; 
        //"Hey ship, what col are you starting on?"
    }

    // Getter for the length of the ship
    public int getLength()
    {
        return length; 
        //"Hey ship, how long are you?"
    }
    
    // Getter for the direction
    public int getDirection()
    {
        return direction; 
        //"Hey ship, what direction are you facing?"
        
        // 0 horizontal
        // 1 vertical
        //-1 not set up
    }

    // Helper method to get a string value from the direction
    private String directionToString()
    {
        //Turns the direction number into a readable word
        // 0 = horizontal
        // 1 = vertical
        //-1 = not set up 
        
        if (direction == HORIZONTAL)
        {
            return "horizontal";
        }
        if (direction == VERTICAL)
        {
            return "vertical";
        }
        return "unset direction";
        
    }
    public boolean isAtLocation(int r, int c)
    {
        for(int i = 0; i < length; i++)
        {
            int checkRow = direction == 1 ? row + i : row;
            int checkCol = direction == 0 ? col + i : col;

            if(checkRow == r && checkCol == c)
            {
                return true;
            }
        }
        return false;
    }

    // Helper method to get a (row, col) string value from the location
    private String locationToString()
    {
        //"Bascially like formats the row and col nicely like '(3,5)"
        if(row != -1 && col != -1)
        {
            return "(" + row + ", " + col + ")";
        }
        return "(unset location)";
    }

    // toString value for this Ship
    public String toString()
    {
        //Decribes the whole ship as a sentence 
        return directionToString() + " ship of length " + getLength() + " at " + locationToString(); 
    }
}