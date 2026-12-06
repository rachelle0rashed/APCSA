public class SongRunner
{
    public static void main(String[] args)
    {
        // Test your Song class here by creating and
        // printing a few songs:
        
        Song song1 = new Song("The Killers", "Mr. Brightside", 3, 42);
        Song song2 = new Song("Ariana Grande", "Anti-Hero", 3, 20);
        Song song3 = new Song("The Weeknd", "Blinding Lights", 3, 20);
        
        song2.setArtist("Taylor Swift");
        
        System.out.println(song1);
        System.out.println();
        System.out.println(song2);
        System.out.println();
        System.out.println(song3);
    }
}