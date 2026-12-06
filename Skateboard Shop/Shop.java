public class Shop 
{
    // Create your instance variables
    private int totalDecksSold; 
    private String name;
    
    // Create your constructor
    public Shop(String n)
    {
        name = n;
        totalDecksSold = 0;
    }
    public void sellDecks(Inventory inventory, int decksToSell)
    {
        if (decksToSell <= 0)
        {
            System.out.println("Cannot sell a non positive number of decks.");
        }
        else if (decksToSell > inventory.getNumberOfDecks())
        {
            System.out.println("There is not enough decks in inventory to sell for that amount.");
        }
        else
        {
            inventory.removeDecks(decksToSell);
            totalDecksSold += decksToSell;
        }
    }
    public void restockInventory(Inventory inventory, int decksToAdd)
    {
        if (decksToAdd <= 0)
        {
            System.out.println("Cannot restock a non-positive number of decks.");
        }
        else
        {
            inventory.addDecks(decksToAdd);
        }
    }
    public int getTotalDecksSold()
    {
        return totalDecksSold;
    }
    
    // Create your instance methods
    
    public String toString()
    {
        return name + " number of decks sold: " + totalDecksSold;
    }
}