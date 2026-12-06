public class ShapeTester
{
    public static void main(String[] args)
    {
        Circle c1 = new Circle(5.0);
        
        System.out.println("Area:" + c1.area());
        System.out.println("Perimeter: " + c1.perimeter());
        
        System.out.println("Area Difference (with radius 3): " + c1.areaDifference(3.0));
        System.out.println("Perimeter Difference (with radius 3): " + c1.perimeterDifference(3.0));
    }
}