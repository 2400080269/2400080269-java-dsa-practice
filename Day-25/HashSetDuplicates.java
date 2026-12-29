import java.util.HashSet;
import java.util.Set;

public class HashSetDuplicates {
    public static void main(String[] args) {
        int[] values = {4, 7, 2, 7, 9, 4};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int value : values) {
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }

        System.out.println("Duplicates: " + duplicates);
    }
}
