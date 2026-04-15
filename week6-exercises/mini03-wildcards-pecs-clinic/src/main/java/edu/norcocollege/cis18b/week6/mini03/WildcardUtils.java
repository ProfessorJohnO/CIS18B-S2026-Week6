package edu.norcocollege.cis18b.week6.mini03;

import java.util.List;

public final class WildcardUtils {

    private WildcardUtils() {
        // Private constructor to prevent instantiation
    }
   
    public static double sumAll(List<? extends Number> values) {
        double total = 0.0;
        for (Number value : values) {
            total += value.doubleValue();
        }
        return total;
    }
  
    public static void addPracticeScores(List<? super Integer> values) {
        values.add(70);
        values.add(75);
        values.add(80);
    }
    
    public static <T> void copyAll(List<? extends T> source, List<? super T> target) {
        target.addAll(source);
    }
}