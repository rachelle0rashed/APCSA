public class Dog
{
    // Add your three private instance variables here:
    private String name;
    private String breed;
    private boolean hasShots;
    

    // Add your constructors here:
    
     public Dog(String dogName, String dogBreed, boolean upToDate)
     {
        name = dogName;
        breed = dogBreed;
        hasShots = upToDate;
         
     }
     
      public Dog(String dogName, String dogBreed)
      {
        name = dogName;
        breed = dogBreed;
        hasShots = false;  
    }
    
    
    
    // Prints out dog information
    public String toString()
    {
        String output = "Name: " + name;
        output += "\nBreed: " + breed;
        
        if(hasShots)
        {
            output += "\nUp to date on shots\n";
        }
        else
        {
            output += "\nMissing shots\n";
        }
        
        return output;
    }
}