public class Textbook extends Book
{
    private int edition; 
    
    public Textbook(String title, double price, int edition)
    {
        super(title, price);
        this.edition = edition;
    }
    
    public int getEdition()
    {
        return edition;
    }
    
    public String getBookInfo()
    {
        return super.getBookInfo() + "-" + price;
    }
    public boolean canSubstituteFor(Textbook otherBook)
    {
        if(this.getEdition() >= otherBook.getEdition() &&
        this.getTitle().equals(otherBook.getTitle()))
        {
            return true; 
        }
        return false;
    }
}