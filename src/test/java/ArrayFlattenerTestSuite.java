import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.jupiter.api.DisplayName;

/**
 * JUnit TestSuite for array components.
 * This suite combines tests for ArrayFlattener and ArrayReversor.
 */
@Suite
@SelectClasses({ArrayFlattenerTest.class, ArrayReversorTest.class})
@DisplayName("Array Components Test Suite")
public class ArrayFlattenerTestSuite {
    // This class remains empty, it is used only as a holder for the above annotations
}

