public class Picture
{
    private String name;
    private String date;
    
    public Picture(String theName, String theDate){
        name = theName;
        date = theDate;
    }
    
    // Add getter and setter methods here.
    // method names should be:
    // getName, setName, getDate, setDate
    
    public String getName()
    {
        return name;
    }
    
    public void setName(String theName)
    {
        name = theName;
    }
    
    public String getDate()
    {
        return date;
    }
    
    public void setDate(String theDate)
    {
        date = theDate; 
    }
}