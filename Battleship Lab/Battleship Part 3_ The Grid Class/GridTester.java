public class GridTester extends ConsoleProgram
{
    public void run()
    {
        Grid grid = new Grid();
        
        // Create a ship of length 3
        
        Ship ship = new Ship(3);
        
        ship.setLocation(2,4);  //row 2, col 4
        ship.setDirection(1);   // 1 = vertical
        
        grid.addShip(ship);
        
        // Show where ships are 
        grid.printShips(); 
        
        System.out.println();
        
        //Show player view (should all be -)
        grid.printStatus();
    }
}