public class Movie
{
    // Create instance variables:
        private String title;
        private int releaseYear; 
        private Director director; 


    // Create the constructor:
    public Movie (String title1, int releaseYear1, Director director1)
    {
        title = title1;
        releaseYear = releaseYear1;
        director = new Director(director1.getName(), director1.getYearsExperience());
        
    }


    // Change the director's name with its instance method
    public void setDirectorName(String newName)
    {
        director.setName(newName);
    }

    // Change the director's years experience with its instance method
    public void setDirectorYears(int newYears)
    {
        director.setYearsExperience(newYears);
    }

    public void setTitle(String newTitle)
    {
        title = newTitle;
    }

    public String getTitle()
    {
        return title;
    }

    public int getReleaseYear()
    {
        return releaseYear;
    }

    public String getDirectorName()
    {
        return director.getName();
    }

    public int getDirectorYears()
    {
        return director.getYearsExperience();
    }

    public String toString()
    {
        return title + " (" + releaseYear + "), directed by " + director;
    }
}