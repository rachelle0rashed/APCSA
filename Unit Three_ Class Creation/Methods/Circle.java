public class Circle
{
    private double radius;
    
    public Circle(double theRadius)
    {
        radius = theRadius;
    }
    
    // Add a method called area that returns the area of a circle
    // using Math.PI
    
    public double area()
    {
    
        return Math.PI * Math.pow(radius, 2);
    }
    
    // Add a method called perimeter that returns the perimeter of a
    // circle using Math.PI
    
    public double perimeter()
    {
    
        return 2 * Math.PI * radius;
    }
    
}