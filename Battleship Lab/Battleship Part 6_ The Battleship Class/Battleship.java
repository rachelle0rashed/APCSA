public class Battleship extends ConsoleProgram
{
    private Player player1; 
    private Player player2;
    
    
    public void run()
    {
        
        System.out.println("Welcome to Battleship!");
        
        // Create two players
        player1 = new Player();
        player2 = new Player();
        
        setupShips();
        
        System.out.println("\nPlayer 1 Ships:");
        player1.printMyShips();
        
        
        System.out.println("\nPlayer 2 Ships:");
        player2.printMyShips();
        
        askForGuess(player1, player2);
    }
    
    private void setupShips()
    {
        Ship[] ships1 = player1.getShips();
        Ship[] ships2 = player2.getShips();
        
        // Player 1 ships
        player1.chooseShipLocation(ships1[0], 0,0,0);
        player1.chooseShipLocation(ships1[1], 2,2,1);
        player1.chooseShipLocation(ships1[2], 4,4,0);
        player1.chooseShipLocation(ships1[3], 6,1,1);
        player1.chooseShipLocation(ships1[4], 8,3,0);
        
        // Player 2 ships
        player2.chooseShipLocation(ships2[0], 1,1,0);
        player2.chooseShipLocation(ships2[1], 3,3,1);
        player2.chooseShipLocation(ships2[2], 5,5,0);
        player2.chooseShipLocation(ships2[3], 7,2,1);
        player2.chooseShipLocation(ships2[4], 9,0,0);
        
        
    }
    
    // Ask the user for a guess and update the game
    private void askForGuess(Player guesser, Player opponent)
    {
        println("\nEnter your guess.");

        int row = readInt("Row (0-9): ");
        int col = readInt("Column (0-9): ");

        boolean hit = opponent.recordOpponentGuess(row, col);
        
        
        if(hit)
        {
            println("Hit!");
            guesser.getOpponentGrid().markHit(row, col);
        }
        else
        {
            println("Miss!");
            guesser.getOpponentGrid().markMiss(row, col);
        }

        println("\nYour Guess Board:");
        guesser.printMyGuesses();
    }
        
}