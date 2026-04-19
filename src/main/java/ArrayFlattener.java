/**
 * ArrayFlattener - A component that flattens 2-D nested arrays into 1-D arrays.
 */
public class ArrayFlattener {

    /**
     * Flattens a 2-dimensional nested array into a 1-dimensional array.
     *
     * @param array a 2-D nested array of integers
     * @return a flattened 1-D array containing all elements from the nested array,
     *         or null if the input is null
     */
    public static int[] flattenArray(int[][] array) {
        // Handle null input
        if (array == null) {
            return null;
        }

        // Calculate the total number of elements
        int totalElements = 0;
        for (int[] row : array) {
            if (row != null) {
                totalElements += row.length;
            }
        }

        // Create the flattened array
        int[] flatArray = new int[totalElements];
        int index = 0;

        // Populate the flattened array
        for (int[] row : array) {
            if (row != null) {
                for (int element : row) {
                    flatArray[index++] = element;
                }
            }
        }

        return flatArray;
    }
}

