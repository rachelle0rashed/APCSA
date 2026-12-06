import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordCount
{

	public static void main(String[] args)
	{
		try
		{
			// File and Scanner setup
			File file = new File("ShakeItOff.txt");
			Scanner input = new Scanner(file);
			
			// Initialize counter and target word
			int numShakes = 0;
			int numYou = 0;
			
			// Process each line of the file
			while (input.hasNext())
			{
				String line = input.nextLine();
				
				String[] arrayLine = line.split(" ");

				for (String word : arrayLine)
				{
				    
					if (word != null && word.equalsIgnoreCase("shake"))
					{
						numShakes++;
					}
					if (word != null && word.equalsIgnoreCase("you"))
					{
						numYou++;
					}
				}
			}
			
			// Clean up and output result
			input.close();
			System.out.println("Number of shakes: " + numShakes);
			System.out.println("Number of you: " + numYou);
		}
		catch (IOException e)
		{
			System.out.println("File not found: " + e.getMessage());
		}
	}
}