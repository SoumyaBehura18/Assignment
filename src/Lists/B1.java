/*Create a LinkedList of strings representing a playlist of songs.
 Implement methods to add a song to the end of the playlist, add a song to the beginning of the playlist, and remove a song from the playlist.
 */
package Lists;
import java.util.LinkedList;
public class B1 {
    private LinkedList<String> songs = new LinkedList<>();

    public void addSong(String song) {
        songs.addLast(song);
    }

    public void addSongAtBeginning(String song) {
            songs.addFirst(song);

    }

    public void removeSong(String song) {
        if (songs.remove(song)) {
            System.out.println("the song has been removed:" + song);

        } else {
                System.out.println(song + "not found in the playlist");
            }

    }

    public void showPlaylist() {
            System.out.println("Playlist: " + songs);
    }

    public static void main(String[] args) {
            B1 playlist = new B1();
            playlist.addSongAtBeginning("Starting Song");
            playlist.addSong("tare zameen par");
            playlist.addSong("give me some sunshine");
            playlist.addSong("give me some rays");
            playlist.showPlaylist();
            playlist.removeSong("tare zameen par");
            playlist.showPlaylist();
        }
}


