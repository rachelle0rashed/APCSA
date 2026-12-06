public class Game
{
    private String name;
    private int year;
    
    private String system;
    private int numPlayers;
    
    // Add constructor here. Constructor should take name then year
    public Game(String n, int y)
    {
        name = n;
        year = y;
        system = "Unknown";;
        
    }
    public Game(String n, int y, String s)
    {
        name = n; 
        year = y;
        system = s;
    }
    
    public Game(String n, int y, String s, int numP)
    {
        name = n; 
        year = y;
        system = s;
        numPlayers = numP;
    }
    
    
    public String toString(){
        return name + " was released in " + year + ".";
    }
    
}