public class KitchenRunner
{
    public static void main(String[] args)
    {
        // Create recipe and three cookbook objects
        Recipe myRecipe = new Recipe("Pancakes", "Flour");
        Cookbook myCookbook = new Cookbook("Breakfast Foods", myRecipe);
        Cookbook myCookbook2 = new Cookbook("All I Need", myRecipe);
        Cookbook myCookbook3 = new Cookbook("I Live for Food", myRecipe);
        
        // Print initial state of recipe and first cookbook
        System.out.println("Original states:\n");
        System.out.println("++ Standalone Recipe ++\n" + myRecipe);
        System.out.println("\n" + myCookbook);

        // First cookbook updates its recipe
        myCookbook.updateRecipeIngredient("Sugar");
        
        // Check if the original Recipe was also changed when the
        // first cookbook updated its recipe
        System.out.println("\nAfter modification to cookbook:\n");
        System.out.println("++ Standalone Recipe ++\n" + myRecipe);
        System.out.println("\n" + myCookbook);
    }
}