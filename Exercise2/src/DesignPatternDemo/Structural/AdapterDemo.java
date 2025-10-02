package DesignPatternDemo.Structural;

interface MediaPlayer {
    void play(String audioType, String fileName);
}

class AudioPlayer implements MediaPlayer {
    public void play(String audioType, String fileName) {
        if ("mp3".equalsIgnoreCase(audioType)) {
            System.out.println("Playing MP3: " + fileName);
        } else if ("vlc".equalsIgnoreCase(audioType)) {
            new VlcPlayerAdapter().play(audioType, fileName);
        }
    }
}

class VlcPlayer {
    void playVlc(String fileName) {
        System.out.println("Playing VLC: " + fileName);
    }
}

class VlcPlayerAdapter implements MediaPlayer {
    private VlcPlayer vlcPlayer = new VlcPlayer();

    public void play(String audioType, String fileName) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            vlcPlayer.playVlc(fileName);
        }
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        MediaPlayer player = new AudioPlayer();
        player.play("mp3", "song.mp3");
        player.play("vlc", "movie.vlc");
    }
}
