package coachs_corner.model;

import java.time.LocalDate;
import java.util.List;

public class Practice {
    private final int practiceId;
    private final LocalDate date;
    private final List<String> focusTags; // e.g. ["routes", "flag pulling"]

    public Practice(int practiceId, LocalDate date, List<String> focusTags) {
        this.practiceId = practiceId;
        this.date = date;
        this.focusTags = focusTags;
    }

    public int getPracticeId() {
        return practiceId;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<String> getFocusTags() {
        return focusTags;
    }
}