/** This class represents a Playlist, which stores a playlist of SongRecord objects in an array
 * it has a maxLength, an array of SongRecord objects, and a current size
 * 
 * @author Otto Halbhuber
 */

public class Playlist{
    private final int maxLength = 50;
    private int size;
    private SongRecord[] playlist;
    private String name;

    /** This is a default constructor that creates a new Playlist object with no songs in it but a capacity for maxLength songs*/
    public Playlist(String name){
        this.name = name;
        playlist = new SongRecord[maxLength];
    }

    /** This is a clone() method that creates a copy of a Playlist object */
    public Object clone(String newName){
        
        Playlist playlistCopy = new Playlist(newName);
        try{
            for(int i = 0; i < size; i++){
                playlistCopy.addSong(playlist[i], i + 1);
            }
        }
        catch(FullPlaylistException e){
            throw new AssertionError("FullPlaylistException during clone");
        }   
        

        return playlistCopy;
    }

    // public Object clone(){
    //     Object playlistCopy = this.clone();

    //     return (Playlist) playlistCopy;
    // }

    /**This method checks if another object is equivalent to the playlist in question
     * @param obj 
     *      another playlist object
    */
    public boolean equals(Object obj){

        if(obj == null || obj.getClass() != this.getClass())
            return false;

        Playlist otherPlaylist = (Playlist) obj;

        if(size != otherPlaylist.size())
            return false;

        for(int i = 1; i < size + 1; i++){
            if(!this.getSong(i).equals(otherPlaylist.getSong(i)))
                return false;
        }

        return true;

    }

    /** This method returns the size of the playlist
     * @return size
     *      the number of songs in the playlist
     */
    public int size(){
        return size;
    }

    /**This method returns the name of the playlist
     * @return name
     *      the name of the playlist
     */
    public String name(){
        return name;
    }

    public static class FullPlaylistException extends Exception{

        public FullPlaylistException(){
            super("The playlist is full");
        }

        public FullPlaylistException(String message){
            super(message);
        }
    }

    /** This method adds a new song to the playlist at a specified position
     * @param song
     *      the SongRecord to be added
     * @param position
     *      the position the song will be added to
     */
    public void addSong(SongRecord song, int position) throws IllegalArgumentException, FullPlaylistException{

        position--;

        if(position > size || position < 0){
            throw new IllegalArgumentException("Position " + position + " for new song is not valid.");
        }
        if(size == maxLength){
            throw new FullPlaylistException("Playlist is full. No more songs can be added.");
        }

        for(int i = size - 1; i >= position; i--){
            playlist[i + 1] = playlist[i];
        }

        playlist[position] = song;

        size++;
    }

    /** This method removes a song at the given position in the playlist
     * @param position
     *      the index of the song that's going to be removed
     */
    public void removeSong(int position) throws IllegalArgumentException{

        position--;

        if(position >= size || position < 0){
            throw new IllegalArgumentException("Given index is not valid: " + position);
        }

        for(int i = position; i < size - 1; i++){
            playlist[i] = playlist[i + 1];
        }

        playlist[size] = null;

        size--;
    }

    /**This method returns the SongRecord at the given position in the playlist 
     * @param position
     *      the position of the song to be returned
     * 
     * @return
     *      returns the SongRecord at the given position
    */

    public SongRecord getSong(int position) throws IllegalArgumentException{

        position--;

        if(position >= size || position < 0){
            throw new IllegalArgumentException("Given index is not valid");
        }

        return playlist[position];
    }

    /** This method prints all songs in the playlist */
    public void printAllSongs(){
        System.out.println();
        //System.out.println("Playlist: "+name);
        System.out.println(String.format("%-10s%-21s%-26s%19s", "Song#", "Title", "Artist", "Duration"));
        System.out.println("----------------------------------------------------------------------------");
        for(int i = 1; i < size + 1; i++){

            System.out.println(String.format("%-10s%-66s", i, playlist[i - 1].toString()));
        }
    }

    /** This method returns a new playlist containing all the songs in a given playlist by the given artist
     * @param originalPlaylist
     *      the originalPlaylist that may contain a variety of artists
     * @param artist
     *      the artist that should have a new playlist dedicated to them
     * 
     * @return 
     *      returns a new Playlist containing only songs by that artist
    */
    public static Playlist getSongsByArtist(Playlist originalPlaylist, String artist){
        Playlist newPlaylist = new Playlist("Songs by " + artist + " in " + originalPlaylist.name());

        int index = 1;
        for(int i = 1; i < originalPlaylist.size() + 1;  i++){
            if(originalPlaylist.getSong(i).getArtist().equals(artist)){
                try{
                    newPlaylist.addSong(originalPlaylist.getSong(i), index);
                }
                catch(FullPlaylistException e){
                    throw new AssertionError("Unexpected FullPlaylistException during getSongsByArtist");
                }

                index++;
            }
        }

        return newPlaylist;
    }

    public void printTwoPlaylists(Playlist otherPlaylist){

        this.printAllSongs();

        otherPlaylist.printAllSongs();
        //System.out.println(String.format("%-"))
        //System.out.println(String.format("%-21s%-26s%19s", "Title", "Artist", "Duration") + "                                      |                                    " + String.format("%-21s%-26s%19s", "Title", "Artist", "Duration"));
        // if(size < otherPlaylist.size()){
        //     for(int i = 0; i < size; i++){
        //         System.out.print(playlist[i].toString());
        //         System.out.print(" | ");
        //         System.out.print(otherPlaylist.getSong(i + 1).toString());
        //     }

        //     for(int i = size; i < otherPlaylist.size(); i++){
        //         System.out.print("                                     | ");
        //         System.out.print(otherPlaylist.getSong(i + 1).toString());
        //     }
        // }
        // else{
        //     for(int i = 0; i < otherPlaylist.size(); i++){
        //         System.out.print(playlist[i].toString());
        //         System.out.print(" | ");
        //         System.out.println(otherPlaylist.getSong(i + 1).toString());
        //     }

        //     for(int i = otherPlaylist.size(); i < size; i++){ 
        //         System.out.print(playlist[i].toString());
        //         System.out.print(" |                                     ");
        //     }
        // }



    }




}