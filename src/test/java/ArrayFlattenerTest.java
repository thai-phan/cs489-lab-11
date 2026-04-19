import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ArrayFlattener component.
 * Tests the flattenArray() method with various input scenarios.
 */
@DisplayName("ArrayFlattener Tests")
public class ArrayFlattenerTest {

    /**
     * Test Case 1: Valid 2-D nested array
     * Given: [[1,3], [0], [4,5,9]]
     * Expected: [1,3,0,4,5,9]
     */
    @Test
    @DisplayName("Test Case 1: Flatten a valid 2-D nested array")
    public void testFlattenValidNestedArray() {
        // Arrange
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] expected = {1, 3, 0, 4, 5, 9};

        // Act
        int[] result = ArrayFlattener.flattenArray(input);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertArrayEquals(expected, result, "Flattened array should match expected output");
    }

    /**
     * Test Case 2: Null input
     * Given: null
     * Expected: null
     */
    @Test
    @DisplayName("Test Case 2: Handle null input gracefully")
    public void testFlattenNullInput() {
        // Arrange
        int[][] input = null;

        // Act
        int[] result = ArrayFlattener.flattenArray(input);

        // Assert
        assertNull(result, "Result should be null when input is null");
    }
}

