public class ArrayRevision {
    public static void main(String[] args) {
        int[] values = {2, 4, 6, 8, 10};
        int sum = 0;
        int evenCount = 0;

        for (int value : values) {
            sum += value;
            if (value % 2 == 0) evenCount++;
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / values.length);
        System.out.println("Even count: " + evenCount);
    }
}
