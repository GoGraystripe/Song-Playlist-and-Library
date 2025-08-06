/** This is a class that represents a library, which is a collection of playlists
 * @author Otto Halbhuber
 */

public class Library{
    private Playlist[] library;
    private int size;
    private final int maxLength = 10;
    private Playlist currentPlaylist;

    /**This is a constructor which initializes the library array to the maximum allowable size of a libary */
    public Library(){
        library = new Playlist[maxLength];
    }

    /**This method clones a library object */
    public Object clone(){
        Library newLibrary = new Library();
        
        for(int i = 0; i < size; i++){
            newLibrary.addPlaylist(library[i], i);
        }

        return newLibrary;
        //add try-catch later
    }

    /**Ths method checks if an object is equal to the Library in question
     * @param
     *      the object that's being compared to the Library object calling the method
     */
    public boolean equals(Object obj){
        //check if the object is a Library

        Library otherLibrary = (Library) obj;

        if(otherLibrary.size() != size){
            return false;
        }

        for(int i = 0; i < size; i++){
            if(!library[i].equals(otherLibrary.getPlaylist(i))){
                return false;
            }
        }

        return true;

    }

    public int size(){
        return size;
    }

    /**This method adds a playlist to the library at the given position
     * 
     * @param playlist
     *      the playlist to the addded
     * 
     * @param position
     *      the index in the library the playlist should be added to
     */
    public void addPlaylist(Playlist playlist, int position){
        position--;

        for(int i = size - 1; i >= position; i--){
            library[i + 1] = library[i];
        }

        library[position]  = playlist;

        size++;
    } 
    
    /** This method removes the playlist at the specified index */
    public void removeSong(int position){
        position--;

        for(int i = position; i < size; i++){
            library[i] = library[i + 1];
        }

        library[size - 1] = null;

        size--;
    }

    public Playlist getPlaylist(int position){
        return library[position];
    }

    public Playlist getPlaylist(String name) throws PlaylistNotFoundException{
        
        
        for(int i = 0; i < size; i++){
            if(library[i].name().equals(name)){
                return library[i];
            }
        }

        throw new PlaylistNotFoundException();

        
    }

    public void printAllPlaylists(){

        for(int i = 0; i < size; i++){
            System.out.println(library[i].name());
        }
    }

    

    
    public static class PlaylistNotFoundException extends Exception{

        public PlaylistNotFoundException(){
            super("The playlist with the name provided was not found in the library.");
        }

        public PlaylistNotFoundException(String message){
            super(message);
        }
    }
    

}