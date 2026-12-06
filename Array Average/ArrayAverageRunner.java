public class ArrayAverageRunner
{
   public static void main(String[] args)
   {
        // Don't change the values in this array
        int[] numArray =  {12, 17, 65, 7, 30, 88};
     
        // Call the class method getAverage with numArray,
        // then print out the results:
     
        
        double average = ArrayAverage.getAverage(numArray);
        
        System.out.print("The average of the array is " + average);
   }
}