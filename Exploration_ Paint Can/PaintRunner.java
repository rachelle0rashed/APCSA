public class PaintRunner
{
    public static void main(String[] args) 
    {
        // Create paint can object and print initial state
        PaintCan can = new PaintCan(5.0, "marigold");
        System.out.println("Initial paint amount: " + can.getPaintAmount());
        
        // Set the amount of paint needed for a project
        double amountNeeded = 3.5;

        // If there is enough paint, use the paint, otherwise tell user
        if (can.canPaint(amountNeeded)) 
        {
            can.usePaint(amountNeeded);
            System.out.println("Paint used. Remaining amount: " + can.getPaintAmount());
        } 
        else 
        {
            System.out.println("Not enough paint.");
        }
        can.setColor("aqua");
        System.out.println("Current color: " + can.getColor());
    }
}