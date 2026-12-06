public class Comet
{
    // Attributes for the Comet class
    private String name;
    private int speed;         // speed in km/s
    private double tailLength; // tail length in km

    // Constructor with three parameters
    public Comet(String cometName, int cometSpeed, double cometTailLength)
    {
        name = cometName;
        
        if(cometSpeed < 0)
        {
            speed = 30;
        }
        else 
        {
            speed = cometSpeed;
        }
        tailLength = cometTailLength;
    }

    // Overloaded constructor that only requires a name.
    public Comet(String cometName)
    {
        name = cometName;
        speed = 20;         // default speed in km/s
        tailLength = 5.0;   // default tail length in km
    }

    public String getName()
    {
        return name;
    }

    public void setName(String newName)
    {
        name = newName;
    }

    public int getSpeed()
    {
        return speed;
    }

    public void setSpeed(int newSpeed)
    {
        speed = newSpeed;
    }

    public double getTailLength()
    {
        return tailLength;
    }

    public void setTailLength(double newTailLength)
    {
        tailLength = newTailLength;
    }

    public String toString()
    {
        return "Comet [name = " + name + ", speed = " + speed + " km/s, tailLength = " + tailLength + " km]";
    }
}