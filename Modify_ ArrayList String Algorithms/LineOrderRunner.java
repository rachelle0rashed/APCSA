import java.util.ArrayList;

public class LineOrderRunner
{
    public static void main(String[] args)
    {
        // Create an ArrayList to store student names
        ArrayList<String> lineOrder = new ArrayList<>();

        // Add 15 student names to the ArrayList
        lineOrder.add("John Smith");
        lineOrder.add("Emily Davis");
        lineOrder.add("Michael Johnson");
        lineOrder.add("Aisha Brown");
        lineOrder.add("David Wilson");
        lineOrder.add("Laura Martinez");
        lineOrder.add("James Anderson");
        lineOrder.add("Jessica Taylor");
        lineOrder.add("Jessica Walker");
        lineOrder.add("Chris Thomas");
        lineOrder.add("Amanda White");
        lineOrder.add("Julio Marquez");
        lineOrder.add("Emma Clark");
        lineOrder.add("Joshua Lewis");
        lineOrder.add("Olivia Robinson");
        
        System.out.println("Original order: ");
        printLineOrder(lineOrder);
        System.out.println("*************************");
        
        // Test your shiftLeft algorithm here
        System.out.println("After shiftLeft: ");
        ArrayList<String> shiftedLeft = LineOrderAlgorithms.shiftLeft(lineOrder);
        printLineOrder(shiftedLeft);
        System.out.println("");
        
        
        // Test your checkPairs algorithm here
        System.out.println("Are Jessica Taylor and Jessica Walker next to each other?");
        System.out.println(LineOrderAlgorithms.checkPairs("Jessica Taylor", "Jessica Walker", lineOrder));
        
        System.out.println("Are John Smith and Olivia Robinson next to each other?");
        System.out.println(LineOrderAlgorithms.checkPairs("John Smith", "Olivia Robinson", lineOrder));
        
    }
    
    public static void printLineOrder(ArrayList<String> lineOrder)
    {
        for (int i = 0; i < lineOrder.size(); i++)
        {
            System.out.println(i+1 + ". " + lineOrder.get(i));
        }
    }
}