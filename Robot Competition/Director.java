public class Director
{
    // Create instance variables:
    private String name; 
    private int yearsExperience;  

    // Create the constructor:
    public Director(String name1, int yearsExperience1)
    {
        name = name1;
        yearsExperience = yearsExperience1;
        
    }



    public void setName(String newName)
    {
        name = newName;
    }

    public void setYearsExperience(int newYears)
    {
        yearsExperience = newYears;
    }

    public String getName()
    {
        return name;
    }

    public int getYearsExperience()
    {
        return yearsExperience;
    }

    public String toString()
    {
        return name + " (" + yearsExperience + " years experience)";
    }
}