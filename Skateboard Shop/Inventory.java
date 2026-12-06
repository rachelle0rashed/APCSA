public class Inventory 
{
    // Create your instance variables
    private int numberOfDecks;
    
    // Create your constructor
     public Inventory(int initialDecks)
    {
        if(initialDecks >= 0)
        {
            numberOfDecks = initialDecks;
        }
        else
        {
            numberOfDecks = 0;
            System.out.println("Initial number of decks cannot be negative. Set to O.");
        }
    }
    
    public int getNumberOfDecks()
    {
        return numberOfDecks;
    }
    
    public void addDecks(int decksToAdd)
    {
        if (decksToAdd > 0)
        {
            numberOfDecks += decksToAdd;
        }
        else 
        {
            System.out.println("Cannot add a non - positive number of decks.");
            
        }
        
    }
    
    public void removeDecks(int decksToRemove)
    {
        if (decksToRemove <= 0)
        {
            System.out.println("Cannot remove a non-positive number of decks.");
        }
        else if (decksToRemove > numberOfDecks)
        {
            System.out.println("Not enough decks in inventory to remove that amount.");
        }
        else
        {
            numberOfDecks -= decksToRemove;
        }
    }
    public String toString()
    {
        return "Number of decks: " + numberOfDecks;
    }
}