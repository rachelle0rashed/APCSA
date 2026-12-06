public class PictureTester
{
    public static void main(String[] args)
    {
        Picture duck = new Picture("Yellow Duck", "2020-01-01");
        
        // Update the name to "Yellow Rubber Ducky"
        
        duck.setName("Yellow Rubber Ducky");
        
        
        // Print out the name
        System.out.println(duck.getName());
        
        // Print out the Date
        System.out.println(duck.getDate());
    }
}