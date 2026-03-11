package utils;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;

public class SoundPlayer {
    private Clip clip;

    public void playBackground() {
        try {
            // Load the audio file as a resource
            InputStream audioSrc = getClass().getResourceAsStream("/music/lol.wav");
            BufferedInputStream bufferedIn = new BufferedInputStream(audioSrc);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);

            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

      
        } catch (Exception e) {
            System.out.println("Music playback failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}