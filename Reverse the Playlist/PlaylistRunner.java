public class PlaylistRunner
{
    public static void main(String[] args)
    {
        String[] mySongs = {"Song A", "Song B", "Song C", "Song D", "Song E"};
        
        // Create playlist object with array of songs:
        
       
        
        Playlist playlist = new Playlist(mySongs);
        
        
        // Print out original list of songs:
        System.out.println("Original Playlist:");
        System.out.println(playlist);
        

        // Reverse and print out new order of songs:
        
        playlist.reverse();
        System.out.println("Reversed Playlist:");
        System.out.println(playlist);
        
        
        
    }
}