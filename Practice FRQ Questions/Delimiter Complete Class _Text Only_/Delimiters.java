public class Delimiters
{
    /** The open and close delimiters. */
    private String openDel;
    private String closeDel;

    /** Constructs a Delimiters object where open is the open
    * delimiter and close is the close delimiter.
    * Precondition: open and close are non-empty strings. 
    */

    public Delimiters(String open, String close)
    {
       openDel = open;
       closeDel = close;
    }

    /** Returns an ArrayList of delimiters from the array tokens, as
    * described in part (a). 
    */ 
    public ArrayList<String> getDelimitersList(String[] tokens)
    {
        //ArrayList containing all the open and close delimiters found in tokens in their original order
       ArrayList<String> delimiters = new ArrayList<String>();
       
       //starts at beginning index 0 and looks every box til end
       for(int i = 0; i < tokens.length; i++)
       {
           String currentToken = tokens[i];
           
           //"Is this string the open tag or the close tag"
           if(currentToken.equals(openDel) || currentToken.equals(closeDel))
           {
               //add to arraylist
               delimiters.add(currentToken);
               
           }
       }
       //return list 
       return delimiters; 
    }
    
    /** Returns true if the delimiters are balanced and false otherwise, as described in part (b). * Precondition: delimiters contains only valid open and close delimiters.
    */
    public boolean isBalanced(ArrayList<String> delimiters)
    { 
        //2 counters track open and close tags
        int openCount = 0;
        int closeCount = 0;
        
        for(int i = 0; i < delimiters.size(); i++)
        {
            String d = delimiters.get(i);
            
            // if string an open delimiter add 1 to openCount;
            if(d.equals(openDel))
            {
                openCount++;
            }
            // if string an close delimiter add 1 to closeCount;
            else if(d.equals(closeDel))
            {
                closeCount++;
            }
            
            //never have more close tags then open
            if(closeCount > openCount)
            {
                return false;
            }
        }
        return openCount == closeCount;
    }
    
}