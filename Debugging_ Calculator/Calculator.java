public class Calculator 
{

    private int total;
    private int value;

    // Constructor
    // Initializes `total` to `startingValue`
    // Initializes `value` to 1
    public Calculator(int startingValue)
    {
        total = startingValue;
        value = 1;
    }

    /**
     * Adds the parameter `value` to `total`
     * Returns updated `total`
     */ 
    public int add(int num)
    {
        total = total + num;
        return total;
    }

    /**
    * Adds the instance variable `value` to `total`
    * Returns the updated `total`
    */
    public int add()
    {
        total += value;
        return total;
    }

    /**
     * Multiplies `total` by the sum of the instance 
     * variable `value` and the parameter 
     * Returns updated `total`
     */
    public int multiply(int num)
    {
        total *= (value + num);
        return total;
    }

    /**
     * Adds `total` and `value` and then multiplies by 2
     * Returns the result
     */
    public int formula()
    {
        int result = (total + value) * 2;
        return result;
    }


    /**
     * Mutator method for the instance variable `value`
     */
    public void setValue(int newValue)
    {
        value = newValue;
    }

    /**
     * Accessor method for the instance variable `value`
     */
    public int getValue()
    {
        return value;
    }

}