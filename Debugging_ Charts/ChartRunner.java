public class ChartRunner
{
    public static void main(String[] args)
    {
        Chart chart1 = new Chart(6, 6);

        // Use this space to call the chart methods in order
        // to debug the class
        
        
        System.out.println("Horizontal Numbering:");
        chart1.setHorizontalNumbering();
        chart1.printChart();

        
        System.out.println("Vertical Numbering:");
        chart1.setVerticalNumbering();
        chart1.printChart();




        

    }
}