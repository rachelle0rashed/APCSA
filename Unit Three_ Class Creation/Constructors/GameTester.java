public class GameTester
{
    public static void main(String[] args)
    {
        Game mario = new Game("Mario Maker 2", 2019);
        
        Game luigi = new Game("Luigi's Mansion 3", 2019);
        
        // Print both games out using the toString
        System.out.println(mario);
        System.out.println(luigi);
    }
}