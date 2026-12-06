public class Star
{
    // Attributes for the Star class
    private String name;
    private double luminosity; // measured in solar units

    // No constructor is defined

    public String getName()
    {
        return name;
    }

    public void setName(String newName)
    {
        name = newName;
    }

    public double getLuminosity()
    {
        return luminosity;
    }

    public void setLuminosity(double newLuminosity)
    {
        luminosity = newLuminosity;
    }

    public String toString()
    {
        return "Star [name = " + name + ", luminosity = " + luminosity + "]";
    }
}