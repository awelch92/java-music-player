package musicplayer.service;

import java.util.Collections;
import java.util.List;
import musicplayer.model.Song;

public class ShuffleUtil {
   public ShuffleUtil() {
   }

   public static void shuffleSongs(List<Song> songs) {
      Collections.shuffle(songs);
   }
}