import java.util.ArrayList;

public class ArrayListRemoverRunner
{
    public static void main(String[] args)
    {
        // Create and populate first list of snack names with consecutive duplicates of different snacks
        ArrayList<String> snacks1 = new ArrayList<String>();
        ArrayListUtility.initialize(snacks1);

        // Display original list
        System.out.println("Original snacks list:");
        ArrayListUtility.printList(snacks1);

        // Try removing "pickle chip" using forward loop
        ArrayListUtility.removeForward(snacks1, "pickle chip");

        // Display list after forward removal
        System.out.println("After removeForward (removing 'gummy worm'): ");
        ArrayListUtility.printList(snacks1);

        // Reset / initialize list with same snacks
        ArrayListUtility.initialize(snacks1);

        // Display second list before backward removal
        System.out.println("Original snacks list (again):");
        ArrayListUtility.printList(snacks1);

        // Try removing "gummy worm" using backward loop
        ArrayListUtility.removeBackward(snacks1, "pickle chip");

        // Display list after backward removal
        System.out.println("After removeBackward (removing 'gummy worm'): ");
        ArrayListUtility.printList(snacks1);
    }
}