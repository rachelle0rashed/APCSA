public class PointRunner 
{
    public static void main(String[] args) 
    {
        
        // Create a point and print it out
        Point p = new Point(5,10);
        System.out.println("Initial Point: ");
        System.out.println(p);
        
        // Move the point and print again
        PointUtility.movePoint(p, 3, 4);
        System.out.println("After moving:");
        System.out.println(p);

        // Reset the point and print again
        PointUtility.resetPoint(p);
        System.out.println("After resetting:");
        System.out.println(p);
        
    }
}