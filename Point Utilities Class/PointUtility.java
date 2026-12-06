public class PointUtility 
{
    // Increases parameter point's position by dx and dy
    public static void movePoint(Point point, int dx, int dy) 
    {
        // Complete this method
        point.setX(point.getX() + dx);
        point.setY(point.getY() + dy);
        
        
        
    }

    // Reset point's position to origin (0,0)
    public static void resetPoint(Point point) 
    {
        // Complete this method
        point.setX(0);
        point.setY(0);
        
    }
}