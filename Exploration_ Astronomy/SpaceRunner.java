public class SpaceRunner
{
    public static void main(String[] args)
    {
        // Create a Star object
        Star myStar = new Star();
        System.out.println(myStar);
        
        myStar.setName("Sirius");
        myStar.setLuminosity(25.5);
        System.out.println("Updated myStar: " + myStar);

        // Create a Comet object
        Comet halley = new Comet("Halley", 70, 10.5);
        System.out.println("\n" + halley);
        
        Comet simpleComet = new Comet("Smith");
        System.out.println(simpleComet);
        
        Comet badComet = new Comet("NegativeSpeed", -50, 12.3);
        System.out.println(badComet);
    }
}