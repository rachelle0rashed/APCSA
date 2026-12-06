public class XYPlot 
{
    private int[][] plot;

    public XYPlot(int[][] plot)
    {
        // Allocate space for the instance variable
        this.plot = new int[plot.length][plot[0].length];

        // Copy in plot's values. This prevents the XYPlot class
        // from making changes to the original plot array
        for (int row = 0; row < plot.length; row++)
        {
            for (int col = 0; col < plot[0].length; col++)
            {
                this.plot[row][col] = plot[row][col];
            }
        }
    }

    // Check for any duplicate coordinates
    public boolean hasDuplicates()
    {
        // Complete this method
        
        for (int i = 0; i < plot.length; i++)
        {
            for (int j = i+1; j < plot.length; j++)
            {
                if (plot[i][0] == plot[j][0] && plot[i][1] == plot[j][1])
                {
                    return true;
                }
            }
        }
        return false;
        
    }

    // Check if all X and Y coordinates are positive
    public boolean allPositive()
    {
        // Complete this method
        
        for (int[] point : plot)
        {
            if (point[0] <= 0 || point[1] <= 0)
            {
                return false;
            }
        }
        return true;
        
        
        
    }

    // Graph coordinates in postive X-Y plane
    public void graphCoordinates()
    {
        String[][] graph = {
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
            {"|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        };

        // Complete this method
        
        for (int[] point : plot)
        {
            int x = point[0];
            int y = point[0];
            
            int row = graph.length - 1 - y;
            int col = x;
            
            if (row >= 0 && row < graph.length && col >= 0 && col < graph[0].length)
                {
                    graph[row][col] = "x";
                }
        }
        
        for (String[] row : graph)
        {
            for (String spot : row)
            {
                System.out.print(spot + " ");
            }
            System.out.println();
        }
    }
}