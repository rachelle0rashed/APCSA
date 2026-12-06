import java.util.Scanner;

public class TicTacToeRunner
{
    public static void main(String[] args)
    {
        // Add your code for this exercise here
        Scanner input = new Scanner(System.in);
        TicTacToe game = new TicTacToe();
        
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("Initial Game Board:");
        
        
        while (game.checkTurn()&& !game.checkWin())
        {
            game.printBoard();
            
            
            boolean validMove = false;
            while(!validMove)
            {
                System.out.print("Enter Your Row Pick: ");
                int row = input.nextInt();
                System.out.print("Enter Your Col Pick: ");
                int col = input.nextInt();
            
                if (game.pickLocation(row, col))
                {
                    game.takeTurn(row, col);
                    validMove = true;
                }
                else
                {
                    System.out.println("That space is taken, or you entered an invalid row/col");
                }
            }
            
        }
        game.printBoard();
        if (game.checkWin())
        {
            if((game.getTurn() - 1) % 2 == 0)
            {
                System.out.println("X wins!");
            }
            else
            {
                System.out.println("O wins!");
            }
        }
            
        else
        {
            System.out.println("It's a tie!");
        }
        
        
    }
}