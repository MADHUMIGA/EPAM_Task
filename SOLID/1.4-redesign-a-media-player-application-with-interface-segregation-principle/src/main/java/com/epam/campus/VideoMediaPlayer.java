package com.epam.campus;

/**
 * Video-only media player
 */
public class VideoMediaPlayer implements VideoPlayer {

    private String currentVideo;

    /**
     * validates the video and plays
     * @param video video name
     */
    @Override
    public void playVideo(String video) {
        if (video == null || video.isBlank()) {
            System.out.println("Invalid video name");
            return;
        }
        currentVideo = video;
        System.out.println("Playing video: " + video);
    }

    /**
     * pauses video if playing
     */
    @Override
    public void pauseVideo() {
        if (currentVideo != null) {
            System.out.println("Pausing video: " + currentVideo);
        } else {
            System.out.println("No video is playing to pause");
        }
    }

    /**
     * stops video if playing
     */
    @Override
    public void stopVideo() {
        if (currentVideo != null) {
            System.out.println("Stopping video: " + currentVideo);
            currentVideo = null;
        } else {
            System.out.println("No video is playing to stop");
        }
    }
}
