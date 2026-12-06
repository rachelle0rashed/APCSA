public class Drone
{
    private String id;
    private String destination;

    public Drone(String id)
    {
        // Initialize variables
        this.id = id;
        this.destination = "None";
        
    }

    /**
     * Assigns a new destination to the drone and updates the 
     * control tower. 
     *
     * @param ct The control tower that tracks drone locations.
     * @param destination The new destination assigned to the drone.
     */
    // Define the assignDestination method here
    
    public void assignDestination(ControlTower ct, String destination)
    {
        this.destination = destination;
        ct.updateDroneLocation(this);
    }


    // Define getId and getDestination methods here
    
    public String getId()
    {
        return this.id;
    }
    
    public String getDestination()
    {
        return this.destination;
    }
    
    // this keyword is not required, but used to clarify source
    public String toString()
    {
        return "Drone ID: " + this.id + " | Destination: " + this.destination;
    }
}