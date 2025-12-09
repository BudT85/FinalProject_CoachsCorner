package coachs_corner.model;

public class PracticeAttendance {
    private final int practiceId;
    private final int playerId;
    private final boolean present;
    private final String notes; // e.g. "worked on backpedal"

    public PracticeAttendance(int practiceId, int playerId, boolean present, String notes) {
        this.practiceId = practiceId;
        this.playerId = playerId;
        this.present = present;
        this.notes = notes;
    }

    public int getPracticeId() {
        return practiceId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public boolean isPresent() {
        return present;
    }

    public String getNotes() {
        return notes;
    }
}