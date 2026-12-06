public class ShipTester extends ConsoleProgram
{
    public void run()
    {
        //Create a ship of lenght 4
        
        Ship ship = new Ship(4);
        
        //test initial state
        System.out.println("Length: " + ship.getLength());
        System.out.println("Location set? " + ship.isLocationSet());
        System.out.println("Direction set? " + ship.isDirectionSet());
        System.out.println(ship);
        System.out.println();
        
        //Set Location
        ship.setLocation(3,5);
        System.out.println("After setting location: ");
        System.out.println("Row: " + ship.getRow());
        System.out.println("Col: " + ship.getCol());
        System.out.println("Location set? " + ship.isLocationSet());
        System.out.println(ship);
        System.out.println();
        
        //Set direction(0 = h, 1 = v)
        ship.setDirection(0);
        System.out.println("After setting direction: ");
        System.out.println("Direction: " + ship.getDirection());
        System.out.println("Direction set?: " + ship.isDirectionSet());
        System.out.println(ship);
    }
}