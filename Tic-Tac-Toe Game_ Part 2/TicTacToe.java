public class TicTacToe
{
   // Copy over code from Tic-Tac-Toe Game, Part 1
private String[][] board;
    private int turn;
    
    // Constructor that initializes the empty game board
    public TicTacToe()
    {
        // Initialize turn and board variables
        turn = 0;
        
        board = new String[3][3];
        for(int r=0; r<3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                board[r][c] = "-";
            }
        }


    }
    
    // Returns true if row and col is a valid, empty space
    public boolean pickLocation(int row, int col)
    {
        // Complete this method
        
        if (row >= 0 && row < 3 && col >= 0 && col < 3)
        {
            return board[row][col].equals("-");
        }
        return false;

    }

    // Places an X or O at location (row, col) based on the turn value
    public void takeTurn(int row, int col)
    {
        // Complete this method
        if(turn % 2 == 0)
        {
            board[row][col] = "X";
        }
        else
        {
            board[row][col] = "O";
        }
        turn++;



        
    }
    
    // Returns the current turn
    public int getTurn()
    {
        // Complete this method
        return turn;


    }

    // Returns true if a single row has three X or O's
    public boolean checkRow()
    {
        // Complete this method
        for(int r = 0; r < 3; r++)
        {
            if(!board[r][0].equals("-")&&
            board[r][0].equals(board[r][1]) && 
            board[r][1].equals(board[r][2]))
            {
                return true;
            }
        }
        return false;



        
    }
    
    // Returns true if a single column has three X or O's
    public boolean checkCol()
    {
        // Complete this method
        for(int c = 0; c < 3; c++)
        {
            if(!board[0][c].equals("-")&&
            board[0][c].equals(board[1][c]) && 
            board[1][c].equals(board[2][c]))
            {
                return true;
            }
        }
        return false;


        
    }

    // Returns true if a diagonal has three X or O's
    public boolean checkDiag()
    {
        // Complete this method
    
        if(!board[0][0].equals("-")&&
        board[0][0].equals(board[1][1]) && 
        board[1][1].equals(board[2][2]))
        {
            return true;
        }
        
        if(!board[0][2].equals("-")&&
        board[0][2].equals(board[1][1]) && 
        board[1][1].equals(board[2][0]))
        {
            return true;
        }
        return false;

        
    }

    // Returns true if the turn count is less than the max (9)
    public boolean checkTurn()
    {
        // Complete this method
        return turn < 9;


    }
    
    // Returns true if someone has won the game
    public boolean checkWin()
    {
        // Complete this method
        return checkRow() || checkCol() || checkDiag();


    }

    // Prints out the board array on to the console
    public void printBoard()
    {
        // Complete this method
        
        System.out.println(" 0 1 2");
        for(int r = 0; r < 3; r++)
        {
            System.out.println(r + "");
            for(int c = 0; c < 3; c++)
            {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();



        
    }
   
   
   
}