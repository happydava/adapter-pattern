package Adapters;

import Media.AudioFormats;
import Media.MediaPlayer;
import Media.OldAudio;

public class AudioAdapter implements MediaPlayer {
    private final OldAudio oldAudio;
    public AudioAdapter() {
        this.oldAudio = new OldAudio();
    }
    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase(AudioFormats.MP3)) {
            oldAudio.playFile(fileName);
        } else if (audioType.equalsIgnoreCase(AudioFormats.WAV)) {
            System.out.println("Playing wav file: " + fileName);
        } else {
            System.out.println("Unsupported format: " + audioType);
        }
    }
}