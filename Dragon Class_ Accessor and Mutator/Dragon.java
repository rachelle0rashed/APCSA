public class Dragon 
{
    // Instance variables
    private String name;
    private int level;
    private boolean canBreatheFire;
    
    // Constructor
    public Dragon(String n, int l)
    {
        name = n;
        level = l;
        canBreatheFire = level >= 70;
    }
    
    // Accessor methods
    public String getName()
    {
        return name;
    }
    public int getLevel()
    {
        return level;
    }
    public boolean isFireBreather()
    {
        return canBreatheFire;
    }
    
    // Mutator methods
    
    public void setName(String n)
    {
        name = n;
    }
    public void setLevel(int l)
    {
        level = l;
        canBreatheFire = level>=70;
    }

    // String representation of the object
    public String toString()
    {
        return "Dragon " + name + " is at level " + level;
    }
}