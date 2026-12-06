public class NotebookUtility 
{    
    /**
     * Advances the current page of a Notebook object 
     * by a specified number of pages
     * Precondition: notebook has been properly initialized
     */
    public static void flipPages(Notebook notebook, int pagesToFlip) 
    {
        // Implement flipPages method
        
        if(pagesToFlip > 0)
        {
            int newPage = notebook.getCurrentPage() + pagesToFlip;
            if(newPage > notebook.getTotalPages())
            {
                notebook.setCurrentPage(notebook.getTotalPages());
        
            }
            else
            {
                notebook.setCurrentPage(newPage);
            }
        }

    }

    /**
     * Sets the current page of a Notebook object back 
     * to the first page
     * Precondition: notebook has been properly initialized
     */
    public static void resetNotebook(Notebook notebook) 
    {
        // Implement resetNotebook method
        notebook.setCurrentPage(1);
    }
}