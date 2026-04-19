import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ArrayReversor Tests")
public class ArrayReversorTest {

    @Test
    @DisplayName("Test Case 1: Reverse flattened array from valid 2-D input")
    public void testReverseValidNestedArray() {
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] flattened = {1, 3, 0, 4, 5, 9};
        int[] expected = {9, 5, 4, 0, 3, 1};

        MockArrayFlattenerService mockService = new MockArrayFlattenerService(flattened);
        ArrayReversor arrayReversor = new ArrayReversor(mockService);

        int[] result = arrayReversor.reverseArray(input);

        assertArrayEquals(expected, result);
        assertTrue(mockService.wasInvoked);
        assertEquals(1, mockService.invokeCount);
        assertSame(input, mockService.lastInput);
    }

    @Test
    @DisplayName("Test Case 2: Return null when input is null")
    public void testReverseNullInput() {
        int[][] input = null;

        MockArrayFlattenerService mockService = new MockArrayFlattenerService(null);
        ArrayReversor arrayReversor = new ArrayReversor(mockService);

        int[] result = arrayReversor.reverseArray(input);

        assertNull(result);
        assertTrue(mockService.wasInvoked);
        assertEquals(1, mockService.invokeCount);
        assertNull(mockService.lastInput);
    }

    private static class MockArrayFlattenerService implements ArrayFlattenerService {
        private final int[] response;
        private boolean wasInvoked;
        private int invokeCount;
        private int[][] lastInput;

        private MockArrayFlattenerService(int[] response) {
            this.response = response;
        }

        @Override
        public int[] flattenArray(int[][] array) {
            wasInvoked = true;
            invokeCount++;
            lastInput = array;
            return response;
        }
    }
}

