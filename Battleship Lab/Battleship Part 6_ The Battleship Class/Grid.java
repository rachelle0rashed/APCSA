public class Grid 
//the Entire 10X10 board
//Grid is basically a 10X10 collection of Location objects
{
    // instance variable
    private Location[][] grid;
    
    //grid is a 2d array
    // Each element inside is a location object
    
    //static variable
    public static final int NUM_ROWS = 10;
    public static final int NUM_COLS = 10;
    
    
   // Create a new Grid. Initialize each Location in the grid
// to be a new Location object.
    public Grid()
    {
        grid = new Location[NUM_ROWS][NUM_COLS];
        // creates the 2D array structure BUT this does NOT
        // create the Location object yet (each spot is null)
        
        
        for(int i = 0; i < NUM_ROWS; i++)
        {
            for (int j = 0; j < NUM_COLS; j++)
            {
                grid[i][j] = new Location(); 
            }
        }
        // Now every single square is a reall Location object
    }

// Mark a hit in this location by calling the markHit method
// on the Location object.  
    public void markHit(int row, int col)
    {
        grid[row][col].markHit();
    }
    
    
// Mark a miss on this location.    
    public void markMiss(int row, int col)
    {
        grid[row][col].markMiss();
    }
    
    
// Set the status of this location object.
    public void setStatus(int row, int col, int status)
    {
        grid[row][col].setStatus(status);
    }
    
    
// Get the status of this location in the grid  
    public int getStatus(int row, int col)
    {
        return grid[row][col].getStatus();
    }


// Return whether or not this Location has already been guessed.
    public boolean alreadyGuessed(int row, int col)   
    {return grid[row][col].checkHit() || grid[row][col].checkMiss();  
    }
    
// Set whether or not there is a ship at this location to the val   
    public void setShip(int row, int col, boolean val)
    {
        //this place or removes a ship on a square
        grid[row][col].setShip(val);
    }

// Return whether or not there is a ship here   
    public boolean hasShip(int row, int col)
    {
        //this checks is a ship exist at that location
        return grid[row][col].hasShip();
    }


// Get the Location object at this row and column position
    public Location get(int row, int col)
    {
        return grid[row][col];
    }

// Return the number of rows in the Grid
    public int numRows()
    {
        return NUM_ROWS;
    }

// Return the number of columns in the grid
    public int numCols()
    {
        return NUM_COLS;
    }


// Print the Grid status including a header at the top
// that shows the columns 1-10 as well as letters across
// the side for A-J
// If there is no guess print a -
// If it was a miss print a O
// If it was a hit, print an X
// A sample print out would look something like this:
// 
//   1 2 3 4 5 6 7 8 9 10 
// A - - - - - - - - - - 
// B - - - - - - - - - - 
// C - - - O - - - - - - 
// D - O - - - - - - - - 
// E - X - - - - - - - - 
// F - X - - - - - - - - 
// G - X - - - - - - - - 
// H - O - - - - - - - - 
// I - - - - - - - - - - 
// J - - - - - - - - - - 


//Prints the grid and whether there is a ship at each location.
//If there is no ship, prints a '-'.
//if there is a ship print 'x'
    public void printStatus()
    {
        //Print Columnn Numbers
        for(int i = 1; i <= NUM_COLS; i++)
        {
            System.out.print(" " + i);
        }
        System.out.println();
        
        char rowLabel = 'A'; 
        
        
        
        // Loop throught each row
        for (int i = 0; i < NUM_ROWS; i++)
        {
            System.out.print(rowLabel++ + " ");
            
            // 1 2 3 4 5 6 7 8 9 10
            //A
            //B
            //C
            //D
            
            
            for (int j = 0; j < NUM_COLS; j++)
            {
                
                //CHECK EACH SQUARE
                if (grid[i][j].checkHit())
                {
                    System.out.print("X ");
                }
                else if (grid[i][j].checkMiss())
                {
                    System.out.print("O ");
                }
                else
                {
                    System.out.print("- ");
                }
                
                
            }
            System.out.println();
        }
    }

// Print the grid and whether there is a ship at each location.
// If there is no ship, you will print a - and if there is a
// ship you will print a X. You can find out if there was a ship
// by calling the hasShip method.
//
//   1 2 3 4 5 6 7 8 9 10 
// A - - - - - - - - - - 
// B - X - - - - - - - - 
// C - X - - - - - - - - 
// D - - - - - - - - - - 
// E X X X - - - - - - - 
// F - - - - - - - - - - 
// G - - - - - - - - - - 
// H - - - X X X X - X - 
// I - - - - - - - - X - 
// J - - - - - - - - X - 

    public void printShips()
    {
        //Print Columnn Numbers
        for(int i = 1; i <= NUM_COLS; i++)
        {
            System.out.print(" " + i);
        }
        System.out.println();
        
        char rowLabel = 'A'; 
        
        
        
        // Loop throught each row
        for (int i = 0; i < NUM_ROWS; i++)
        {
            System.out.print(rowLabel++ + " ");
            
            // 1 2 3 4 5 6 7 8 9 10
            //A
            //B
            //C
            //D
            
            
            for (int j = 0; j < NUM_COLS; j++)
            {
                
                //CHECK EACH SQUARE
                if (grid[i][j].hasShip())
                {
                    System.out.print("X ");
                }
                else
                {
                    System.out.print("- ");
                }
                
                
            }
            System.out.println();
        }
    }





    public void addShip(Ship s)
    {
        int row = s.getRow();
        int col = s.getCol();
        int length = s.getLength();

        
        if(s.getDirection() == 1) // vertical
        {
            if(row + length > NUM_ROWS)
            {
                System.out.println("Ship goes off the board!");
                return;
            }

            for(int i = 0; i < length; i++)
            {
                grid[row + i][col].setShip(true);
            }
        }
        else if(s.getDirection() == 0) // horizontal
        {
            if(col + length > NUM_COLS)
            {
                System.out.println("Ship goes off the board!");
                return;
            }

            for(int i = 0; i < length; i++)
            {
                grid[row][col + i].setShip(true);
            }
        }    
            
        else
        {
            System.out.println("INVALID PARAMETERS");
        }
    }
}