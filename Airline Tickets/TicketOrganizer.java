import java.util.ArrayList;

public class TicketOrganizer
{
    // Instance variable to store the list of all tickets
    private ArrayList<AirlineTicket> tickets;

    // Constructor that initializes the tickets list
    public TicketOrganizer(ArrayList<AirlineTicket> tickets)
    {
        this.tickets = tickets;
    }

    // Prints the names of passengers grouped by boarding group.
    // Boarding groups range from 1 to 5. Each group should be printed with the corresponding passenger names below it.
    public void printPassengersByBoardingGroup()
    {
        for (int group = 1; group <= 5; group++)
        {
            System.out.println("Boarding Group " + group + ":");
            for (AirlineTicket ticket : tickets)
            {
                if (ticket.getBoardingGroup() == group)
                {
                    System.out.println(ticket.getName());
                }
                
            }
        }
    }

    // Checks whether any two passengers standing next to each other in line
    // have the same row and boarding group, meaning they can board together.
    // If so, print both names. If not, print that no passengers can board together.
    public void canBoardTogether()
    {
        // Write your code here
        
        boolean found = false;
        for (int i = 0; i < tickets.size() - 1; i++)
        {
            AirlineTicket current = tickets.get(i);
            AirlineTicket next = tickets.get(i + 1);
            if (current.getRow() == next.getRow() && current.getBoardingGroup() == next.getBoardingGroup())
            {
                System.out.println(current.getName() + " can board with " + next.getName() + ". ");
                found = true; 
            }
        }
        if (!found)
        {
            System.out.println("There are no passengers with the same row and boarding group.");
        }
    }

    // Returns the list of tickets (getter method)
    public ArrayList<AirlineTicket> getTickets()
    {
        return tickets;
    }
}