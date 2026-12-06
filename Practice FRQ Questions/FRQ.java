import java.util.Random;

public Problem Class
{
    private String operator;
    private int num1;
    private int num2;
    
    public Problem(String operator, int min, int max)
    {
        this.operator = operator;
        Random rand = new Random();
        
        this.num1 = rand.nextInt((max - min)) + 1) + min;
        this.num2 = rand.nextInt((max - min) + 1) + min;
    }
    
    public Problem(String operator)
    {
        this(operator, 0, 10);
    }
    
    public double answer()
    {
        if(operator.equals("+"))
        {
            return (double) num1 + num2;
        }
        if(operator.equals("-"))
        {
            return (double) num1 - num2;
        }
        if(operator.equals("*"))
        {
            return (double) num1 * num2;
        }
        if(operator.equals("/"))
        {
            return (double) num1 / num2;
        }
        return 0; 
    }
    public String toString()
    {
        return num1 + " " + operator  + " " + num2 + " = ";
    }
}