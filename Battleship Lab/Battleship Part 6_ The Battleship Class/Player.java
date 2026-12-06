public class Player
{
    // These are the lengths of all of the ships.
    private static final int[] SHIP_LENGTHS = {2, 3, 3, 4, 5};
    
    //Instance variables 
    private Ship[] ships; //list of ships
    private Grid myGrid; //this player's grid 
    private Grid opponentGrid; // grid to track guesses on opponent 
    
    //constructor
    public Player()
    {
        ships = new Ship[SHIP_LENGTHS.length];
        
        //Creates ships using lenghts array
        
        for(int i = 0; i < SHIP_LENGTHS.length; i++)
        {
            ships[i] = new Ship(SHIP_LENGTHS[i]);
        }
        //Create both grids
        myGrid = new Grid();
        opponentGrid = new Grid();
    }
    
    
    
    // for the testing: chooseing the ship location
    private int shipsPlaced = 0; //count of ships added to grid
    
    public void chooseShipLocation(Ship s, int row, int col, int direction)
    {
        if(shipsPlaced >= SHIP_LENGTHS.length)
        {
            System.out.println("Already placed all ships!");
            return;
        }
        
        s.setLocation(row, col);
        s.setDirection(direction);
        myGrid.addShip(s);
        shipsPlaced++;
    }
    
    public Ship[] getShips()
    {
        return ships;
    }
    // Print your ships on the grid
    public void printMyShips()
    {
        myGrid.printShips();
    }

    // Print opponent guesses
    public void printOpponentGuesses()
    {
        myGrid.printStatus();
    }

    // Print your guesses
    public void printMyGuesses()
    {
        opponentGrid.printStatus();
    }

    // Record a guess from the opponent
    public boolean recordOpponentGuess(int row, int col)
    {
        if(myGrid.hasShip(row, col))
        {
            myGrid.markHit(row, col);
            return true;
        }
        else 
        {
            myGrid.markMiss(row, col);
            return false;
        }
    }
    
    public Grid getOpponentGrid()
    {
        return opponentGrid;
    }
    
}