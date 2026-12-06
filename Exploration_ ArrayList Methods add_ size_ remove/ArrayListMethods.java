import java.util.ArrayList;

public class ArrayListMethods
{
    public static void main(String[] args) 
    {
        // Create an ArrayList that stores String objects
        ArrayList<String> fruit = new ArrayList<String>();
        
        //add 3 fruits to the ArrayList
        fruit.add("Apple");
        fruit.add("Banana");
        fruit.add("Cherry");
        
        // Print the elemrnts currently in the list

        System.out.println("Elements in the list: " + fruit);
        
        // add Mango to the list and print a message if its added successfully
        if (fruit.add("Mango")) 
        {
            System.out.println("I am adding mangoes. They are my favorite!");
        }
        
        // Print the size of the list after adding Mango
        System.out.println("There are " + fruit.size() + " elements in the list now: " + fruit);
        
        // add blueberry at index 1 
        
        fruit.add(1, "Blueberry");
        
        // add passionfruit at index 3
        fruit.add(3, "Passionfruit");
        
        // Print updates size and contents of the list
        System.out.println("There are " + fruit.size() + " elements in the list now: " + fruit);
        
        //remove the fruit at index 2
        fruit.remove(2);
        
        //print the updated size and the contents of the list
        System.out.println("There are " + fruit.size() + " elements in the list now: " + fruit);
        
        //add a fruit to the ArrayList
        fruit.add("Strawberry");
        
        // add Pineapple at index 4 
        fruit.add(4, "Pineapple");
        
        //Print the updated size of the ArrayList
        System.out.println("Updated size of the list: " + fruit.size());
        
        //remove the fruit at index 0 (the one i like the least)
        fruit.remove(0);
        
    }
}