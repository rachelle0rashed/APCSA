public class LEDBoardControl
{
    // Creates alternating horizontal stripes of 0s and 1s 
    // on the incoming 2D array board
    public static void horizontalStripes(int[][] board)
    {
        // Complete this method
        for (int r = 0; r < board.length; r++)
        {
            for(int c = 0; c < board[r].length; c++)
            {
                if (r%2==0)
                {
                    board[r][c] = 1;
                }
                else
                {
                    board[r][c]=0;
                }
            }
        }
        
        
    }

    // Creates alternating vertical stripes of 0s and 1s 
    // on the incoming 2D array board
    public static void verticalStripes(int[][] board)
    {
        // Complete this method
        for (int r = 0; r < board.length; r++)
        {
            for(int c = 0; c < board[r].length; c++)
            {
                if (c%2==0)
                {
                    board[r][c] = 1;
                }
                else
                {
                    board[r][c]=0;
                }
            }
        }
        
        
        
    }

    public static void printBoard(int[][] board)
    {
        for (int[] row : board)
        {
            for (int led : row)
            {
                System.out.print(led + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}