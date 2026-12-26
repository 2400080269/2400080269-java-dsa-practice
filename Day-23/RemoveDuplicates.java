import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] values = {1, 1, 2, 2, 3, 4, 4, 5};
        int uniqueCount = 0;

        for (int i = 0; i < values.length; i++) {
            if (i == 0 || values[i] != values[i - 1]) {
                values[uniqueCount] = values[i];
                uniqueCount++;
            }
        }

        System.out.println(Arrays.toString(Arrays.copyOf(values, uniqueCount)));
    }
}
