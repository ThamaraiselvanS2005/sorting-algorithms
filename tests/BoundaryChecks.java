import java.util.Arrays;

public class BoundaryChecks {
    public static void main(String[] args) {
        int[][] inputs = {{}, {1}, {3, -1, 3, 0}, {4, 3, 2, 1}, {1, 2, 3}};
        for (int[] input : inputs) {
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] bubble = input.clone();
            BubbleSort.bubble(bubble);
            assert Arrays.equals(bubble, expected);
            SelectionSort.sort(input);
            assert Arrays.equals(input, expected);
        }
        int[] values = {3, 1, 2};
        CyclicSort.cyclic(values);
        assert Arrays.equals(values, new int[]{1, 2, 3});
        assert Arrays.equals(SetMismatch.missingNumber(new int[]{2, 2}), new int[]{2, 1});
        System.out.println("Boundary checks passed.");
    }
}
