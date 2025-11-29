import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;
import components.map.Map.Pair;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Dhruv, Angel
 *
 */
public abstract class MapTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     * Test constructor when empty.
     */
    @Test
    public final void testNoArgumentConstructor() {
        // Declare variables.
        Map<String, String> s = this.constructorTest();
        Map<String, String> sExpected = this.constructorRef();

        // Compare.
        assertEquals(sExpected, s);
    }

    /**
     * Test constructor when not empty.
     */
    @Test
    public final void testArgumentConstructor() {
        //Declare variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4");

        // Compare.
        assertEquals(sExpected, s);
    }

    /**
     * Test add when empty.
     */
    @Test
    public final void testAddOnEmptyMap() {
        // Declare variables.
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef("1", "2");

        s.add("1", "2");
        // Compare.
        assertEquals(sExpected, s);
    }

    /**
     * Test add when not empty.
     */
    @Test
    public final void testAddOnNonEmptyMap() {
        // Declare variables.
        Map<String, String> s = this.createFromArgsTest("1", "2");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4");

        s.add("3", "4");
        // Compare.
        assertEquals(sExpected, s);
    }

    /**
     * Test remove when empty.
     */
    @Test
    public final void testRemoveOnEmptyMap() {
        // Declare variables.
        Map<String, String> s = this.createFromArgsTest("1", "2");
        Map<String, String> sExpected = this.createFromArgsRef();

        Pair<String, String> remove = s.remove("1");

        // Compare.
        assertEquals(sExpected, s);
        assertEquals("1", remove.key());
        assertEquals("2", remove.value());
    }

    /**
     * Test remove when not empty.
     */
    @Test
    public final void testRemoveOnNonEmptyMap() {
        // Declare variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4");

        Pair<String, String> remove = s.remove("5");

        // Compare.
        assertEquals(sExpected, s);
        assertEquals("5", remove.key());
        assertEquals("6", remove.value());
    }

    /**
     * Test removeAny when empty.
     */
    @Test
    public final void testRemoveAnyOnEmptyMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2");

        Pair<String, String> removeAny = s.removeAny();

        assertEquals(sExpected.hasKey(removeAny.key()), true);
        sExpected.remove(removeAny.key());
        assertEquals(sExpected, s);
    }

    /**
     * Test removeAny when not empty.
     */
    @Test
    public final void testRemoveAnyOnNonEmptyMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4", "5", "6");

        Pair<String, String> removeAny = s.removeAny();

        assertEquals(sExpected.hasKey(removeAny.key()), true);
        sExpected.remove(removeAny.key());
        assertEquals(sExpected, s);
    }

    /**
     * Test value when not empty.
     */
    @Test
    public final void testValueOnNonEmptyMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4", "5", "6");

        String value = s.value("3");

        assertEquals(sExpected, s);
        assertEquals("4", value);
    }

    /**
     * Test hasKey when true.
     */
    @Test
    public final void testHasKeyOnTrueMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4", "5", "6");

        boolean hasKey = s.hasKey("3");

        assertEquals(sExpected, s);
        assertEquals(true, hasKey);
    }

    /**
     * Test hasKey when false.
     */
    @Test
    public final void testHasKeyOnFalseMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4", "5", "6");

        boolean hasKey = s.hasKey("7");

        assertEquals(sExpected, s);
        assertEquals(false, hasKey);
    }

    /**
     * Test size when not empty.
     */
    @Test
    public final void testSizeOnNonEmptyMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest("1", "2", "3", "4", "5",
                "6");
        Map<String, String> sExpected = this.createFromArgsRef("1", "2", "3",
                "4", "5", "6");

        int size = s.size();

        assertEquals(sExpected, s);
        assertEquals(3, size);
    }

    /**
     * Test size when empty.
     */
    @Test
    public final void testSizeOnEmptyMap() {
        // Declare Variables.
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();

        int size = s.size();

        assertEquals(sExpected, s);
        assertEquals(0, size);
    }

}
