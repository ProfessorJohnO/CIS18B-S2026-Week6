package edu.norcocollege.cis18b.week6.mini02;

public class TypeInferenceUtilitiesDemo {

    public static <L, R> Pair<L, R> pair(L left, R right) {
        return new Pair<>(left, right);
    }

    public static <T> T chooseSecond(T first, T second) {
        return second;
    }
    // changes
    public static <T> T chooseNonNull(T first, T second) {
        
        if (first != null) {

            return first;
        } else if (second != null) {

            return second;
        } else {
            
            return null;
        }
    }

    public static void main(String[] args) {
        Pair<String, Integer> studentScore = pair("Ada", 98);
        String secondName = chooseSecond("Ada", "Grace");
        String explicitValue = TypeInferenceUtilitiesDemo.<String>chooseSecond(null, "fallback");
        // changes
        String nonNull = chooseNonNull(null, "testSecond");

        System.out.println("Pair: " + studentScore);
        System.out.println("Second name: " + secondName);
        System.out.println("Explicit value: " + explicitValue);
        // changes
        System.out.println("Choosing non null: " + nonNull);
    }
}
