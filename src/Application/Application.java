package Application;

import Adapters.AudioAdapter;
import Media.AudioFormats;
import Media.MediaPlayer;

public class Application {
    public void run() {
        MediaPlayer player = new AudioAdapter();
        player.play(AudioFormats.MP3, "song.mp3");
        player.play(AudioFormats.WAV, "song.wav");
        player.play("mp4", "video.mp4"); // unsupported example
    }
}
