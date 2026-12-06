import java.util.ArrayList;

public class ArrayListMethods 
{
    public static void main(String[] args) 
    {
        // Create an ArrayList of Strings
        ArrayList<String> veggies = new ArrayList<String>();
        // Add elements to the ArrayList and print it out
        veggies.add("Carrot");
        veggies.add("Zuchinni");
        veggies.add("Corn");
        veggies.add("Pepper");
        
        //Print all elements currenty in the list
        System.out.println("Elements in list: " + veggies);
        System.out.println("\n----------------------\n");
        
       
        
        //Retrieve the elements currently in the list
        String element1 = veggies.get(2);
        System.out.println(element1);
        
        //the list remains unchanges after get90
        System.out.println("Elements in list: " + veggies);
        System.out.println("\n----------------------\n"); //formatting to create space
        
        //Print the number of elements currently in the list
        System.out.println("Size of the list: " + veggies.size());
        
        
        
        //Replace the element at index 1 with "Broccoli"
        //The set() method returns the old value that was replaced
        String element2 = veggies.set(1, "Broccoli");
        System.out.println(element2); // prints "Zuchinni"
        
        //Replace the element at index 0 with "Cauliflower"
        veggies.set(0, "Cauliflower");
        
        //Prints the updated lists after replacements
        System.out.println("Elements in list: " + veggies);
        
        //Get the second item (index 1) from the veggies list
        String secondVeggies = veggies.get(1);
        System.out.println("Second item in the list: " + secondVeggies);
        
        //Replace the first element with your favorite vegetable
        veggies.set(0, "Spinach");
        
        //Prints the updated list
        System.out.println("Updated list: " + veggies);
    }
}