public class PaintCan
{
    private double paintAmount;
    private String color;

    public PaintCan(double initialPaint, String col) 
    {
        paintAmount = initialPaint;
        color = col;
    }
    public String getColor() 
    {
        return color;
    }
    public void setColor(String newColor) 
    {
        color = newColor;
    }

    public boolean canPaint(double requiredAmount) 
    {
        return paintAmount >= requiredAmount;
    }
    
    public void usePaint(double amount) 
    {
        paintAmount = paintAmount - amount;
    }

    public double getPaintAmount() 
    {
        return paintAmount;
    }

    public void setPaintAmount(double amount) 
    {
        paintAmount = amount;
    }
    
    public String toString()
    {
        return "Can of " + color + " paint with " + paintAmount + " gallons.";
    }
}