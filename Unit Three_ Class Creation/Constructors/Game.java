public class Game
{
    private String name;
    private int year;
    
    // Add constructor here. Constructor should take name then year
    public Game(String n, int y)
    {
        name = n;
        year = y;
    }
    
    
    
    public String toString(){
        return name + " was released in " + year + ".";
    }
    
}