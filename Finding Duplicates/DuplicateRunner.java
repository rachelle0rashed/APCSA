public class DuplicateRunner 
{
    public static void main (String[] args)
    {
        // Integer array to test methods
        int[] numbers = {1, 1, 5, 3, 5, 5};
        
        // Check for the presence of duplicates in numbers,
        // and count the number of adjacent duplicate pairs:
        
        boolean hasDupes = Duplicates.hasDuplicates(numbers);
        int adjacentCount = Duplicates.countAdjacentDuplicates(numbers);
        
        System.out.println("Has Duplicates: " + hasDupes);
        System.out.println("Number of adjacent duplicate pairs: " + adjacentCount);
        
        
        
    }
}