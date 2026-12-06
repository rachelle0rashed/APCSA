public class VirtualPet 
{
    private String name;
    private int hunger;
    private int happiness;
    private int energy;

    // Constructor to initialize the pet's attributes: creates a new pet with a random starting hunger, happiness, and energy level
    public VirtualPet(String pName) 
    {
        name = pName;
        hunger = (int)(Math.random() * 6);  // Random value between 0 and 5
        happiness = (int)(Math.random() * 6) + 5;// Random value between 5 and 10
        energy = (int)(Math.random() * 6) + 5; // Random value between 5 and 10
    }

    // Method to feed the pet decreases hunger by 1–3 points (minimum 0). Improves pet's condition by feeding it.
    public void feed() 
    {
        hunger -= (int)(Math.random() * 3) + 1; // Random value between 1 and 3
        if (hunger < 0) 
        {
            hunger = 0;
        }
        System.out.println(name + " is fed.");
        checkStatus();
    }

    // Method to play with the pet Increases happiness by 1–3 points (max 10), decreases energy by 1–2 points (min 0).
    public void play() 
    {
        happiness += (int)(Math.random() * 3) + 1;  // Random value between 1 and 3
        energy -= (int)(Math.random() * 2) + 1;  // Random value between 1 and 2
        if (energy < 0) 
        {
            energy = 0;
        }
        if (happiness > 10)
        {
            happiness = 10;
        }
        System.out.println(name + " is playing.");
        checkStatus();
    }

    // Method to make the pet fall asleep increases energy by 2–4 points (max 10). Represents the pet resting to recover energy.
    public void sleep() 
    {
        energy += (int)(Math.random() * 3) + 2;  // Random value between 2 and 4
        if (energy > 10) 
        {
            energy = 10;
        }
        System.out.println(name + " is sleeping.");
        checkStatus();
    }
    
    // clean(): Makes the pet cleaner and happier. Slightly reduces hunger.
    public void clean() 
    {
        happiness += (int)(Math.random() * 2) + 1;
        hunger += 1;
        
        if (happiness > 10) 
        
        happiness = 10;
        System.out.println(name + " has been cleaned and feels happy!");
        checkStatus();
    }
    
    //Simulates time passing by increasing hunger (0–2), decreasing happiness (0–2), and decreasing energy (0–2).
    public void passTime()
    {
        hunger += (int)(Math.random() * 3);  // Hunger increases by a random value between 0 and 2
        happiness -= (int)(Math.random() * 3);  // Happiness decreases by a random value between 0 and 2
        energy -= (int)(Math.random() * 3);  // Energy decreases by a random value between 0 and 2
    }
    //Checks if hunger >= 10, happiness <= 0, or energy <= 0.
    // If any condition is true, the pet runs away and the game ends.
    public boolean checkRunAway()
    {
        if (hunger >= 10 || happiness <= 0 || energy <= 0) 
        {
            System.out.println("Oh no! " + name + " has run away...");
            return true;
        }
        else
        {
            return false;
        }
    }

    // Method to check and print the current status of the pet
    public void checkStatus() 
    {
        System.out.println("Status:");
        System.out.println("Hunger level: " + hunger);
        System.out.println("Happiness level: " + happiness);
        System.out.println("Energy level: " + energy);
        System.out.println("**********************");
    }
}