public class MaximumWindowSum {
    public static void main(String[] args) {
        int[] values = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += values[i];
        }

        int maxSum = windowSum;

        for (int i = k; i < values.length; i++) {
            windowSum += values[i] - values[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        System.out.println("Maximum sum: " + maxSum);
    }
}
