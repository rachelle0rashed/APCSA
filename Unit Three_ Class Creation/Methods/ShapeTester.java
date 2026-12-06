public class ShapeTester
{
    public static void main(String[] args)
    {
        // Create a circle and print the perimeter and area
        
        Circle c1 = new Circle(5.0);
        
        System.out.println("Area:" + c1.area());
        System.out.println("Perimeter: " + c1.perimeter());
        
    }
}