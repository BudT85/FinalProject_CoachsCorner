package coachs_corner.app;

import coachs_corner.ds.BinarySearchTree;
import coachs_corner.ds.SinglyLinkedList;
import coachs_corner.ds.MergeSort;
import coachs_corner.model.Player;
import coachs_corner.model.GameStat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CoachsCornerApp {

    public static void main(String[] args) {
        System.out.println("=== Coach's Corner Demo ===");

        // 1. Use BinarySearchTree to store players by ID
        BinarySearchTree<Integer, Player> roster = new BinarySearchTree<>();
        roster.put(12, new Player(12, "Mason", "Todd", 10, "mason@example.com", "555-0001"));
        roster.put(7,  new Player(7, "Hunter", "Todd", 8, "hunter@example.com", "555-0002"));
        roster.put(3,  new Player(3, "Jayden", "Smith", 11, "jayden@example.com", "555-0003"));

        System.out.println("\nRoster (in-order by ID):");
        for (Player p : roster.inOrderValues()) {
            System.out.println("  " + p);
        }

        // 2. Use SinglyLinkedList to track a chain of GameStat entries
        SinglyLinkedList<GameStat> gameStats = new SinglyLinkedList<>();

        GameStat masonGame1 = new GameStat(1, 12, LocalDate.now());
        masonGame1.setMetric("catches", 3);
        masonGame1.setMetric("tds", 1);
        masonGame1.setMetric("flagPulls", 2);

        GameStat hunterGame1 = new GameStat(1, 7, LocalDate.now());
        hunterGame1.setMetric("catches", 1);
        hunterGame1.setMetric("tds", 0);
        hunterGame1.setMetric("flagPulls", 4);

        gameStats.addLast(masonGame1);
        gameStats.addLast(hunterGame1);

        System.out.println("\nRaw Game Stats (linked list):");
        for (GameStat gs : gameStats) {
            System.out.println("  " + gs);
        }

        // 3. Convert to List and use MergeSort to sort by impact score
        List<GameStat> statsList = new ArrayList<>();
        for (GameStat gs : gameStats) {
            statsList.add(gs);
        }

        MergeSort.sort(statsList, Comparator.comparingInt(GameStat::getImpactScore).reversed());

        System.out.println("\nGame Stats sorted by impact score (descending):");
        for (GameStat gs : statsList) {
            System.out.println("  Player " + gs.getPlayerId() +
                               " impactScore=" + gs.getImpactScore() +
                               " -> " + gs);
        }

        System.out.println("\n=== Demo complete ===");
    }
}
