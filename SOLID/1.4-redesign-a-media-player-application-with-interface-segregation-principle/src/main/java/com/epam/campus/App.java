package com.epam.campus;

/**
 * Redesigned a Media Player Application with Interface Segregation Principle
 */
public class App {
    public static void main(String[] args) {

        // Audio-only player
        AudioPlayer audioPlayer = new MusicPlayer();
        audioPlayer.playAudio("Classical Symphony");
        audioPlayer.pauseAudio();
        audioPlayer.stopAudio();

        System.out.println();

        // Video-only player
        VideoPlayer videoPlayer = new VideoMediaPlayer();
        videoPlayer.playVideo("BigBuckBunny.mp4");
        videoPlayer.pauseVideo();
        videoPlayer.stopVideo();

        System.out.println();

        // Optional: Advanced player with both
        AdvancedMediaPlayer advancedPlayer = new AdvancedMediaPlayer();
        advancedPlayer.playAudio("Jazz Track");
        advancedPlayer.playVideo("Nature Documentary.mp4");
    }
}
