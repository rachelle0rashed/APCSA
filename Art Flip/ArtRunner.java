public class ArtRunner
{
    public static void main(String[] args)
    {
        String[][] art1 = {
            {" ", "|", " ", "|", "_", "_", "_", " ", " ", " ", " ", " "},
            {"|", " ", " ", " ", " ", " ", "@", "|", "_", "_", "_", " "},
            {"|", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", "O"},
            {"|", " ", " ", " ", " ", "|", "_", "_", "_", "_", "|", " "},
            {"|", "_", "_", "_", "_", "|", " ", " ", " ", " ", " ", " "}
        };
        
        // Create new Art object and print original art:
        
        Art art = new Art(art1);
        System.out.println("Original Art:");
        System.out.println(art);

        // Flip Art horizontally and print the results:
        
        art.flipHorizontally();
        System.out.println("Flipped Horizontally:");
        System.out.println(art);
        
    }
}