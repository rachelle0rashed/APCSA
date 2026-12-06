public class WarehouseRunner 
{
    public static void main(String[] args)
    {
        // Instantiate a Warehouse object with an initial
        // stock level for all products
        
        Warehouse warehouse = new Warehouse(20);
        
        
        // Display all stocks
        
        warehouse.displayStock();
        
    }
}