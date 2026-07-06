package com.webapptest.pomodorotimerjavafx;
import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class AudioPlayer {

    String filePath = "src/main/audioFiles/soundreality-notification-center-443093.wav";
    File file = new File(filePath);
    AudioPlayer(){
    }

    public void playSound(){
        try(AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            System.out.println("file found!...");
            clip.start();
        } catch (IOException e) {
            System.out.println("IOException");;
        } catch (LineUnavailableException e) {
            System.out.println("Line unavailable exception");;
        } catch (RuntimeException e) {
            System.out.println("runtime exception");;
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported audio file exception");;
        }
    }

}
