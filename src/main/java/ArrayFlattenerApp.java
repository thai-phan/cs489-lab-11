import java.util.Arrays;

/**
 * ArrayFlattenerApp - A command-line application demonstrating the ArrayFlattener component.
 */
public class ArrayFlattenerApp {

    public static void main(String[] args) {
        System.out.println("=== ArrayFlattener Command-Line Application ===\n");

        // Example 1: Valid 2-D nested array
        System.out.println("Example 1: Flattening a valid 2-D nested array");
        int[][] nestedArray = {{1, 3}, {0}, {4, 5, 9}};
        System.out.println("Input: " + Arrays.deepToString(nestedArray));
        int[] flatArray = ArrayFlattener.flattenArray(nestedArray);
        System.out.println("Output: " + Arrays.toString(flatArray));
        System.out.println();

        // Example 2: Null input
        System.out.println("Example 2: Handling null input");
        int[][] nullArray = null;
        System.out.println("Input: " + nullArray);
        int[] nullResult = ArrayFlattener.flattenArray(nullArray);
        System.out.println("Output: " + nullResult);
        System.out.println();

        // Example 3: Additional test case - empty nested array
        System.out.println("Example 3: Flattening an empty nested array");
        int[][] emptyArray = {};
        System.out.println("Input: " + Arrays.deepToString(emptyArray));
        int[] emptyResult = ArrayFlattener.flattenArray(emptyArray);
        System.out.println("Output: " + Arrays.toString(emptyResult));
        System.out.println();

        // Example 4: Single element nested arrays
        System.out.println("Example 4: Flattening single element nested arrays");
        int[][] singleElements = {{1}, {2}, {3}};
        System.out.println("Input: " + Arrays.deepToString(singleElements));
        int[] singleResult = ArrayFlattener.flattenArray(singleElements);
        System.out.println("Output: " + Arrays.toString(singleResult));
    }
}

