/**
 * Local implementation of ArrayFlattenerService.
 */
public class ArrayFlattenerServiceImpl implements ArrayFlattenerService {

    @Override
    public int[] flattenArray(int[][] array) {
        return ArrayFlattener.flattenArray(array);
    }
}

