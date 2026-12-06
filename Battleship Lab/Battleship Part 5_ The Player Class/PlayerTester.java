public class PlayerTester extends ConsoleProgram
{
    public void run()
    {
      Player player = new Player();
        
        // Create ships to place
        Ship ship1 = new Ship(2);
        Ship ship2 = new Ship(3);
        Ship ship3 = new Ship(3);
        Ship ship4 = new Ship(4);
        Ship ship5 = new Ship(5);
        
        player.chooseShipLocation(ship1, 0, 0, 0);
        player.chooseShipLocation(ship2, 2, 1, 1);
        player.chooseShipLocation(ship3, 4, 3, 0);
        player.chooseShipLocation(ship4, 6, 2, 1);
        player.chooseShipLocation(ship5, 8, 0, 0);
        
        // Print where ships are placed
        System.out.println("Player Ship Grid:");
        player.printMyShips();
        
        
        System.out.println("\nOpponent guesses (0,0):");
        boolean result1 = player.recordOpponentGuess(0, 0);
        System.out.println(result1 ? "Hit!" : "Miss!");
        
        System.out.println("\nOpponent guesses (5,5):");
        boolean result2 = player.recordOpponentGuess(5, 5);
        System.out.println(result2 ? "Hit!" : "Miss!");
        
        // Show updated grid with hits/misses
        System.out.println("\nOpponent Guess Results on Your Grid:");
        player.printOpponentGuesses();
        
    }
}