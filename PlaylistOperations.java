/** This class represents the possible playlist operations
 * @author Otto Halbhuber
 */

import java.util.Scanner;

public class PlaylistOperations{
    public static void main(String[] args) throws IllegalArgumentException, Playlist.FullPlaylistException, Library.PlaylistNotFoundException{
        
        Scanner scanner = new Scanner(System.in);
        
        Playlist currentPlaylist = null;
        Library library = new Library();
        introPrompt();

        currentPlaylist = new Playlist("Default Playlist");
        library.addPlaylist(currentPlaylist, 1);

        while(true){

            if(!scanner.hasNext()){
                break;
            }
            
            String userResponse = scanner.next();   

            try{ 
                
                if(userResponse.equals("N") || userResponse.equals("n")){
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    currentPlaylist = new Playlist(name);

                    library.addPlaylist(currentPlaylist, 1);

                    System.out.println("New Playlist Created: "+currentPlaylist.name());
                }

                if(userResponse.equals("V") || userResponse.equals("v")){
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    currentPlaylist = library.getPlaylist(name);

                    System.out.println("Current Playlist Switched To "+currentPlaylist.name());
                }

                if(userResponse.equals("C") || userResponse.equals("c")){
                    scanner.nextLine();
                    System.out.print("Name Of Clone: ");
                    String name = scanner.nextLine();

                    Playlist newPlaylist = (Playlist) currentPlaylist.clone(name);
                    library.addPlaylist(newPlaylist, 1);

                    currentPlaylist = newPlaylist;
                }

                if(userResponse.equals("E") || userResponse.equals("e")){
                    scanner.nextLine();
                    System.out.print("Name Of Other Playlist: ");
                    String name = scanner.nextLine();

                    currentPlaylist.printTwoPlaylists(library.getPlaylist(name));
                }

                if(userResponse.equals("D") || userResponse.equals("d")){
                    for(int i = 0; i < library.size(); i++){
                        System.out.println(library.getPlaylist(i).name());
                    }
                }

                if(userResponse.equals("A") || userResponse.equals("a")){
                    scanner.nextLine();
                    System.out.print("Enter the song title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter the song artist: ");
                    String artist = scanner.nextLine();
                    System.out.print("Enter the song length (minutes): ");
                    int minutes = scanner.nextInt();
                    System.out.print("Enter the song length (seconds): ");
                    int seconds = scanner.nextInt();
                    System.out.print("Enter the position: ");
                    int position = scanner.nextInt();
                    scanner.nextLine();
                    currentPlaylist.addSong(new SongRecord(title, artist, minutes, seconds), position);
                    System.out.print("\nSong Added: " + title + " By " + artist);
                    
                }

                if(userResponse.equals("G") || userResponse.equals("g")){
                    scanner.nextLine();
                    System.out.print("Enter the position: ");
                    int position = scanner.nextInt();
                    System.out.println(currentPlaylist.getSong(position));
                }

                if(userResponse.equals("R") || userResponse.equals("r")){
                    scanner.nextLine();
                     System.out.print("Enter the position: ");
                    int position = scanner.nextInt();
                    currentPlaylist.removeSong(position);
                     System.out.println("Song Removed at position " + position);
                }

                if(userResponse.equals("P") || userResponse.equals("p")){
                    scanner.nextLine();
                    
                    currentPlaylist.printAllSongs();
                    System.out.println();
                }

                if(userResponse.equals("B") || userResponse.equals("b")){
                    scanner.nextLine();
                    System.out.print("Artist: ");
                    
                    String artist = scanner.nextLine();
                    
                    Playlist artistSongs = Playlist.getSongsByArtist(currentPlaylist, artist);

                    artistSongs.printAllSongs();

                    System.out.println();

                }

                if(userResponse.equals("S") || userResponse.equals("s")){
                    scanner.nextLine();
                     System.out.println("There are " + currentPlaylist.size() + " song(s) in the current playlist.");

                }

                if(userResponse.equals("Q") || userResponse.equals("q")){
                    scanner.nextLine();
                    System.out.println("Program terminating normally...");
                    break;
                }
            }
            catch(NullPointerException e){
                System.out.println("No playlist was created.");
            }

            System.out.println();
        }

        


    }

    public static void introPrompt(){
        System.out.println("N) Add A New Playlist");
        System.out.println("V) Change Current Playlist");
        System.out.println("C) Copy Another Playlist");
        System.out.println("E) Compare Two Playlists");
        System.out.println("D) Print All Playlists");
        System.out.println("A) Add Song");
        System.out.println("B) Print Songs by Artist");
        System.out.println("G) Get Song");
        System.out.println("R) Remove Song");
        System.out.println("P) Print All Songs");
        System.out.println("S) Size");
        System.out.println("Q) Quit");
        System.out.println();
    }
}

