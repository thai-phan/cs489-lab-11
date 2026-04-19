import java.util.Arrays;

/**
 * Console app demonstrating ArrayReversor.
 */
public class ArrayReversorApp {

    public static void main(String[] args) {
        ArrayFlattenerService flattenerService = new ArrayFlattenerServiceImpl();
        ArrayReversor arrayReversor = new ArrayReversor(flattenerService);

        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] output = arrayReversor.reverseArray(input);

        System.out.println("Input  : " + Arrays.deepToString(input));
        System.out.println("Output : " + Arrays.toString(output));
    }
}

