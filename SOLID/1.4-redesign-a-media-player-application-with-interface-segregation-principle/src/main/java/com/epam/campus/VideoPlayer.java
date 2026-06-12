package com.epam.campus;

/**
 * Interface for video playback functionality
 */
public interface VideoPlayer {
    void playVideo(String video);
    void pauseVideo();
    void stopVideo();
}