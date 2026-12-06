public class DroneRunner
{
    public static void main(String[] args)
    {
        // Create a control tower instance
        
        ControlTower tower = new ControlTower();
        
        
        // Create drone objects
        
        Drone drone1 = new Drone("A1");
        Drone drone2 = new Drone("B7");
        Drone drone3 = new Drone("C9");
        
        // Assign destinations to drones
        
        drone1.assignDestination(tower, "Warehouse 17");
        drone2.assignDestination(tower, "Delivery Zone");
        drone3.assignDestination(tower, "Warehouse 6");
        
        // Print out the tower's tracking status
        System.out.println();
        System.out.println(tower);
        
    }
}