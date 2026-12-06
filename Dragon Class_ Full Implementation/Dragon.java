// Import your code from the Dragon Class: Accessor and Mutator exercise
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
    
    public void gainExperience(int levelsGained)
    {
        level += levelsGained;;
        canBreatheFire = level >= 70;
        System.out.println(name + " gained " + levelsGained + "levels and is now on level " + level);
    }
    
    public void attack()
    {
        System.out.println("Attack!");
        char symbol;
        int count = 0;
        if(canBreatheFire)
        {
            symbol = '>';
        }
        else
        {
            symbol = '~';
        }
        for(int i = 0; i < level; i++)
        {
            System.out.print(symbol);
            count++;
            if(count % 10 == 0)
            {
                System.out.println();
            }
        }
        if(count % 10 != 0)
        {
            System.out.println();
        }
    }
    
    public int getDefenseRating()
    {
        int rating = level * 3;
        if (canBreatheFire)
        {
            rating += 30;
        }
        return rating;
    }
    
}