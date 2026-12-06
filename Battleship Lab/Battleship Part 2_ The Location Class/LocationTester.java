public class LocationTester extends ConsoleProgram
{
    public void run()
    {
        Location loc = new Location();
        
        //test initial state
        System.out.println("Initial state:");
        System.out.println("Has ship? " + loc.hasShip());
        System.out.println("Is unguessed? " + loc.isUnguessed());
        System.out.println("Was hit? " + loc.checkHit());
        System.out.println("Was miss? " + loc.checkMiss());
        System.out.println();
    }
}