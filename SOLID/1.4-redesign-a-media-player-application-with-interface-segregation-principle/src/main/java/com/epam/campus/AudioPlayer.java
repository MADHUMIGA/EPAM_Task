package com.epam.campus;

/**
 * Interface for audio playback functionality
 */
public interface AudioPlayer {
    void playAudio(String track);
    void pauseAudio();
    void stopAudio();
}