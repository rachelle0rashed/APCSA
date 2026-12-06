public class SkateboardShopRunner 
{
    public static void main(String[] args) 
    {
        // Use this space to test our your classes and methods
        
        // Suggested tests: adding objects, printing objects, and
        // calling each of your methods.
        
        Inventory inventory = new Inventory(50);
        Shop shop = new Shop("Sk8t 4 Life");
        
        System.out.println("-- Initial State --");
        System.out.println(inventory);
        System.out.println(shop);
        System.out.println();
        
        
        System.out.println("-- Sells 30 decks --");
        shop.sellDecks(inventory, 30);
        System.out.println(inventory);
        System.out.println(shop);
        System.out.println();
        
        System.out.println("-- Attempt to sell 50 decks --");
        shop.sellDecks(inventory, 50);
        System.out.println(inventory);
        System.out.println(shop);
        System.out.println();
        
        
        System.out.println("-- Restock 100 decks --");
        shop.restockInventory(inventory, 100);
        System.out.println(inventory);
        System.out.println(shop);
        

    }
}