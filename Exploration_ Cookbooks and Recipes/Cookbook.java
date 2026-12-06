public class Cookbook
{
    private String name;
    private Recipe recipe;
    
    // 2-parameter constructor. Its recipe is a recipe object
    public Cookbook(String bookName, Recipe inputRecipe)
    {
        name = bookName;
        recipe = new Recipe(inputRecipe.getName(), inputRecipe.getIngredient());
    }
    
    // Updates the recipe attribute using its own instance method
    public void updateRecipeIngredient(String newIngredient)
    {
        recipe.setIngredient(newIngredient);
    }

    public void setBookName(String newName)
    {
        name = newName;
    }
    
    public Recipe getRecipe()
    {
        return recipe;
    }

    public String getBookName()
    {
        return name;
    }

    public String toString()
    {
        return "== " + name + " Cookbook Recipe ==\n" + recipe.toString();
    }
}