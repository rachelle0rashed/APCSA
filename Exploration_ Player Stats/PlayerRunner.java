public class PlayerRunner 
{
    public static void main(String[] args) 
    {
        // Create Player objects
        Player player1 = new Player("Gamer123", 50000, 10);
        Player player2 = new Player("ShadowNinja", 75000, 12);
        Player player3 = new Player("PixelMaster", 90000, 10);

        // Update scores and levels
        player1.updateScore(120000);
        player1.levelUp();
        player2.levelUp();
        player2.updateScore(85000);

        // Display player information
        System.out.println(player1);
        System.out.println(player2);
        System.out.println(player3);

        // Find and display the top player
        Player topPlayer = Player.findTopPlayer(player1, player2, player3);
        System.out.println("Top Player: " + topPlayer.getUsername() + " with Level " + topPlayer.getLevel() + " and High Score of " + topPlayer.getHighScore());

        // Display total number of players
        System.out.println("Total Players: " + Player.getTotalPlayers());
        System.out.println("Total Levels-Ups: " + Player.getTotalLevelUps());
        
    }
}