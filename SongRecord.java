/** This class represents a song record, which has a title, artist, a length in minutes and seconds, 
 * 
 * @author Otto Halbhuber
 */

public class SongRecord{
    private String title;
    private String artist;
    private int minutes;
    private int seconds;

    /**
     * 
     * this is a default constructor used to create a new SongRecord object with no parameters
     */

    public SongRecord(){
        this.title = "";
        this.artist = "";
        this.minutes = 0;
        this.seconds = 0;
    }

    /**
     * This is a constructor used to create a new SongRecord object
     * @param title
     *      the title of the song
     * @param artist
     *      the artist for the song
     * @param minutes
     *      the length of the song in minutes
     * @param seconds
     *      the remaining length of the song in seconds
     *
     */

    public SongRecord(String title, String artist, int minutes, int seconds) throws IllegalArgumentException{
        if(minutes < 0)
            throw new IllegalArgumentException("Length in minutes must be non-negative");
        if(seconds < 0 || seconds > 59)
            throw new IllegalArgumentException("Length in seconds must be between 0 and 59");
        this.title = title;
        this.artist = artist;
        this.minutes = minutes;
        this.seconds = seconds;
        
    }

    /**
     * This is a method that gives the title of a SongRecord object
     * @return title
     *      the title of the SongRecord object
     */

    public String getTitle(){
        return title;
    }

    /**
     * This is a method that sets the title of a SongRecord object
     * 
     * @param title
     *      The new title of the SongRecord
     *      
     */
    public void setTitle(String title){
        this.title = title; 
    }

    /**
     * This is a method that gives the artist of a SongRecord object
     * 
     * @return artist
     *      the artist of the SongRecord object
     */

    public String getArtist(){
        return artist;
    }

    /** This a method that sets the artist of a SongRecord object
     * 
     * @param artist
     *      the new artist of the SongRecord object
    */

    public void setArtist(String artist){
        this.artist = artist;
    }

    /** This is a method that returns the minutes of a SongRecord object
     * @return minutes
     *      the length of the song in minutes
    */

    public int getMinutes(){
        return minutes;
    }

    /** This is a method that sets the minutes of a SongRecord object
     * @param minutes
     *      the new minutes length of a song
    */


    public void setMinutes(int minutes) throws IllegalArgumentException{
        if(minutes < 0)
            throw new IllegalArgumentException("Length of song in minutes must be non-negative");
        this.minutes = minutes;
    }

    /** This is a method that returns the additional seconds of a SongRecord object
     * @return seconds
     *      the additional length of a song in seconds
     * 
    */

    public int getSeconds(){
        return seconds;
    }

    /** This is a method that that sets the additional seconds of a SongRecord object
     * @param seconds
     *      the new additional length of a song in seconds
    */

    public void setSeconds(int seconds) throws IllegalArgumentException{
        if(seconds < 0 || seconds > 59)
            throw new IllegalArgumentException("Additional length of song in seconds must be between 0 and 59");
        this.seconds = seconds;
    }

    /** This is a method that returns all the information in a SongRecord object as a String */

    public String toString(){
        String length = "";
        if(seconds < 10) length = "" + minutes + ":0"+seconds;
        else length = "" + minutes + ":" + seconds;
        return String.format("%-21s%-26s%19s", title, artist, length);

    }

    /** This is a method that checks if two SongRecord objects are equal */

    public boolean equals(SongRecord song){
        if(title.equals(song.getTitle()) && artist.equals(song.getArtist()) && minutes == song.getMinutes() && seconds == song.getSeconds())
            return true;
        
        return false;
    }
}