import java.util.Arrays;

public class TwoPointersReverse {
    public static void main(String[] args) {
        int[] values = {10, 20, 30, 40, 50, 60};
        int left = 0;
        int right = values.length - 1;

        while (left < right) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(values));
    }
}
