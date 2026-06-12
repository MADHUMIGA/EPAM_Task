package com.epam.campus;

/**
 * Audio & Video media player
 */
public class AdvancedMediaPlayer implements AudioPlayer, VideoPlayer {

    private String currentAudio;
    private String currentVideo;

    // --- AudioPlayer methods ---
    @Override
    public void playAudio(String track) {
        if (track == null || track.isBlank()) {
            System.out.println("Invalid audio track name");
            return;
        }
        currentAudio = track;
        System.out.println("Playing audio track: " + track);
    }

    @Override
    public void pauseAudio() {
        if (currentAudio != null) {
            System.out.println("Pausing audio track: " + currentAudio);
        } else {
            System.out.println("No audio is playing to pause");
        }
    }

    @Override
    public void stopAudio() {
        if (currentAudio != null) {
            System.out.println("Stopping audio track: " + currentAudio);
            currentAudio = null;
        } else {
            System.out.println("No audio is playing to stop");
        }
    }

    // --- VideoPlayer methods ---
    @Override
    public void playVideo(String video) {
        if (video == null || video.isBlank()) {
            System.out.println("Invalid video name");
            return;
        }
        currentVideo = video;
        System.out.println("Playing video: " + video);
    }

    @Override
    public void pauseVideo() {
        if (currentVideo != null) {
            System.out.println("Pausing video: " + currentVideo);
        } else {
            System.out.println("No video is playing to pause");
        }
    }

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
