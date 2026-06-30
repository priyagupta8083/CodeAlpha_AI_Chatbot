
package util;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundPlayer {

    private SoundPlayer() {
    }

    /**
     * Play any .wav file
     */
    public static void play(String filePath) {

        try {

            File file = new File(filePath);

            if (!file.exists()) {
                System.out.println("Sound file not found : " + filePath);
                return;
            }

            AudioInputStream audioInputStream =
                    AudioSystem.getAudioInputStream(file);

            Clip clip = AudioSystem.getClip();

            clip.open(audioInputStream);

            clip.start();

        } catch (UnsupportedAudioFileException e) {

            System.out.println("Unsupported audio format.");

        } catch (LineUnavailableException e) {

            System.out.println("Audio line unavailable.");

        } catch (IOException e) {

            System.out.println("Unable to load sound file.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    /**
     * Message notification sound
     */
    public static void playMessageSound() {

        play("resources/sounds/message.wav");

    }

    /**
     * Button click sound
     */
    public static void playClickSound() {

        play("resources/sounds/click.wav");

    }

}