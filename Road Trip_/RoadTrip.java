import java.util.ArrayList;

public class RoadTrip
{
    // Add instance variable to store the list of GeoLocations
    
    private ArrayList<GeoLocation> stops;

    // Constructor initializes the ArrayList
    public RoadTrip()
    {
        stops = new ArrayList<GeoLocation>();
    }
    

    // Creates a GeoLocation and adds it to the list
    public void addStop(String name, double latitude, double longitude)
    {
        // Your code goes here
        GeoLocation location = new GeoLocation(name, latitude, longitude);
        stops.add(location);
        
        
    }

    // Returns the number of locations in the trip
    public int getNumberOfStops()
    {
        // Your code goes here
        return stops.size();
        
    }

    // Returns the total distance of the trip
    public double getTripLength()
    {
        // Your code goes here
        double totalDistance = 0.0;
        for (int i = 0; i < stops.size() - 1; i++)
        {
            totalDistance += stops.get(i). distanceFrom(stops.get(i + 1));
            
        }
        return totalDistance;
    }

    // Returns a numbered list of all stops
    public String toString()
    {
        // Your code goes here
        String result = "";
        for (int i = 0; i < stops.size(); i++)
        {
            result += (i+1) + ". " + stops.get(i).toString() + "\n";
        }
        return result;
    }
}