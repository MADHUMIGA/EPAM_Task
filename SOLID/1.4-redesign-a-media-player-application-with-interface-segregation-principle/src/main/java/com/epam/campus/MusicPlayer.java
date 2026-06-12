package com.epam.campus;

/**
 * Audio-only media player
 */
public class MusicPlayer implements AudioPlayer {

    private String currentTrack;

    /**
     * validates and start music
     * @param track name
     */
    @Override
    public void playAudio(String track) {
        if (track == null || track.isBlank()) {
            System.out.println("Invalid track name");
            return;
        }
        currentTrack = track;
        System.out.println("Playing audio track: " + track);
    }

    /**
     * pauses the music if playing
     */
    @Override
    public void pauseAudio() {
        if (currentTrack != null) {
            System.out.println("Pausing audio track: " + currentTrack);
        } else {
            System.out.println("No audio is playing to pause");
        }
    }

    /**
     * stops the music if playing
     */
    @Override
    public void stopAudio() {
        if (currentTrack != null) {
            System.out.println("Stopping audio track: " + currentTrack);
            currentTrack = null;
        } else {
            System.out.println("No audio is playing to stop");
        }
    }
}
