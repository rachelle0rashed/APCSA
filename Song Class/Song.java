public class Song
{
    // Instance variables
    private String artist;
    private String title;
    private int minutes;
    private int seconds;

    // Song constructor
    public Song(String artist, String title, int minutes, int seconds)
    {
		// Complete this constructor
		this.artist = artist; 
		this.title = title;
		this.minutes = minutes;
		this.seconds = seconds;
    }

	/**
	* Returns value of artist
	* @return artist
	*/
	public String getArtist() 
	{
		// Complete this method
		return this.artist;
	}

	/**
	* Sets new value of artist
	* @param artist Updated artist
	*/
	public void setArtist(String artist) 
	{
		// Complete this method
		this.artist = artist;
	}

	/**
	* Returns value of title
	* @return title
	*/
	public String getTitle() 
	{
		// Complete this method
		return this.title;
	}

	/**
	* Sets new value of title
	* @param title Updated title
	*/
	public void setTitle(String title) 
	{
		// Complete this method
		this.title = title;
		
	}

	/**
	* Returns value of minutes
	* @return minutes
	*/
	public int getMinutes() 
	{
		// Complete this method
		return this.minutes;
	}

	/**
	* Sets new value of minutes
	* @param minutes Updated minutes
	*/
	public void setMinutes(int minutes) 
	{
		// Complete this method
		this.minutes = minutes;
	}

	/**
	* Returns value of seconds
	* @return seconds
	*/
	public int getSeconds() 
	{
		// Complete this method
		return this.seconds;
	}

	/**
	* Sets new value of seconds
	* @param seconds Updated seconds
	*/
	public void setSeconds(int seconds) 
	{
		// Complete this method
		this.seconds = seconds;
	}

	/**
	* Create string representation of Song for printing
	* @return String of the song
	*/
	public String toString() 
	{
		return "artist= " + this.artist + "\ntitle= " + this.title + "\nTime= " + this.minutes + ":" + this.seconds;
	}
}