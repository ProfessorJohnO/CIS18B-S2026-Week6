package edu.norcocollege.cis18b.week6.mini03;

import java.util.ArrayList;
import java.util.List;

public class WildcardsPecsClinic {

    public static void main(String[] args) {
        List<Number> gradedScores = List.of(100, 85.5, 80);
        double total = WildcardUtils.sumAll(gradedScores);

        List<Number> practice = new ArrayList<>();
        WildcardUtils.addPracticeScores(practice);
        // changes
        List<String> practice2 = new ArrayList<>();
        WildcardUtils.practiceString(practice2);

        List<Integer> copySource = List.of(70, 75, 80);
        List<Number> copiedValues = new ArrayList<>();
        WildcardUtils.copyAll(copySource, copiedValues);
        // Creates new list of Strings then is copied
        List<String> copyString = List.of("Clara", "Henry", "Bill");
        List<String> copiedNames = new ArrayList<>();
        WildcardUtils.copyAll(copyString, copiedNames);

        // Invariance reminder: List<Integer> is not a subtype of List<Number>.
        System.out.printf("Total score: %.1f%n", total);
        System.out.println("After practice adds: " + practice);
        System.out.println("Copied values: " + copiedValues);
        System.out.println("Copied names: " + copiedNames);
    }
}