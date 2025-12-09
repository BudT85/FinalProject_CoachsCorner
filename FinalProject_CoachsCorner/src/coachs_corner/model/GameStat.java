package coachs_corner.model;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents stats for a single player in a single game.
 *
 * Example metrics:
 *  - "flagPulls" -> 5
 *  - "catches"   -> 3
 *  - "tds"       -> 1
 *  - "targets"   -> 6
 */
public class GameStat {

    private final int gameId;
    private final int playerId;
    private final LocalDate gameDate;

    // Flexible bag of metrics; keys are metric names, values are integer counts.
    private final Map<String, Integer> metrics = new HashMap<>();

    public GameStat(int gameId, int playerId, LocalDate gameDate) {
        if (gameId <= 0) {
            throw new IllegalArgumentException("gameId must be positive.");
        }
        if (playerId <= 0) {
            throw new IllegalArgumentException("playerId must be positive.");
        }
        if (gameDate == null) {
            throw new IllegalArgumentException("gameDate is required.");
        }
        this.gameId = gameId;
        this.playerId = playerId;
        this.gameDate = gameDate;
    }

    public int getGameId() {
        return gameId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public LocalDate getGameDate() {
        return gameDate;
    }

    /**
     * Set a metric to an exact value (overwrites any existing value).
     * Example: setMetric("flagPulls", 5)
     */
    public void setMetric(String name, int value) {
        validateMetricName(name);
        if (value < 0) {
            throw new IllegalArgumentException("Metric value cannot be negative: " + name);
        }
        metrics.put(normalizeName(name), value);
    }

    /**
     * Increment a metric by delta (can be negative to decrement).
     * If the metric doesn't exist, it starts at 0.
     * Example: addToMetric("flagPulls", 1)
     */
    public void addToMetric(String name, int delta) {
        validateMetricName(name);
        String key = normalizeName(name);
        int current = metrics.getOrDefault(key, 0);
        int updated = current + delta;
        if (updated < 0) {
            throw new IllegalArgumentException("Metric cannot go below 0: " + name);
        }
        metrics.put(key, updated);
    }

    /**
     * Returns the value of a metric, or defaultValue if not present.
     */
    public int getMetric(String name, int defaultValue) {
        String key = normalizeName(name);
        return metrics.getOrDefault(key, defaultValue);
    }

    /**
     * Returns an unmodifiable view of all metrics.
     */
    public Map<String, Integer> getAllMetrics() {
        return Collections.unmodifiableMap(metrics);
    }

    /**
     * Optional helper: a crude "score" to rank players by impact.
     * You can tweak this formula or ignore it if you don't need it.
     */
    public int getImpactScore() {
        int tds       = getMetric("tds", 0);
        int catches   = getMetric("catches", 0);
        int flagPulls = getMetric("flagPulls", 0);

        // Super basic weighting: TDs > catches > flag pulls
        return tds * 6 + catches * 2 + flagPulls;
    }

    private void validateMetricName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Metric name is required.");
        }
    }

    private String normalizeName(String name) {
        return name.trim().toLowerCase();
    }

    @Override
    public String toString() {
        return "GameStat{" +
                "gameId=" + gameId +
                ", playerId=" + playerId +
                ", gameDate=" + gameDate +
                ", metrics=" + metrics +
                '}';
    }
}