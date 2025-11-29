import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.naturalnumber.NaturalNumber;

/**
 * JUnit test fixture for {@code NaturalNumber}'s constructors and kernel
 * methods.
 *
 * @author Angel Paudel,Dhruv Bhumbla
 *
 */
public abstract class NaturalNumberTest {

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new number
     * @ensures constructorTest = 0
     */
    protected abstract NaturalNumber constructorTest();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorTest = i
     */
    protected abstract NaturalNumber constructorTest(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorTest)
     */
    protected abstract NaturalNumber constructorTest(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorTest = n
     */
    protected abstract NaturalNumber constructorTest(NaturalNumber n);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @return the new number
     * @ensures constructorRef = 0
     */
    protected abstract NaturalNumber constructorRef();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorRef = i
     */
    protected abstract NaturalNumber constructorRef(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorRef)
     */
    protected abstract NaturalNumber constructorRef(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorRef = n
     */
    protected abstract NaturalNumber constructorRef(NaturalNumber n);

    /**
     * Test for Default Constructor.
     */
    @Test
    public final void testDefaultConstructor() {
        NaturalNumber n1 = this.constructorTest();
        NaturalNumber n2 = this.constructorRef();
        assertEquals(n1, n2);
    }

    /**
     * Test for Int Constructor for 0.
     */
    @Test
    public final void testIntConstructorfor0() {
        NaturalNumber n = this.constructorTest(0);
        NaturalNumber n2 = this.constructorRef(0);
        assertEquals(n, n2);
    }

    /**
     * Test for Int Constructor for non zero.
     */
    @Test
    public final void testIntConstructorfor1() {
        NaturalNumber n1 = this.constructorTest(1);
        NaturalNumber n2 = this.constructorRef(1);
        assertEquals(n1, n2);
    }

    /**
     * Test for Int Constructor for many digit.
     */
    @Test
    public final void testIntConstructorfor123() {
        NaturalNumber n1 = this.constructorTest(123);
        NaturalNumber n2 = this.constructorRef(123);
        assertEquals(n1, n2);
    }

    /**
     * Test for string Constructor for zero.
     */
    @Test
    public final void testStringConstructorfor0() {
        NaturalNumber n1 = this.constructorTest("0");
        NaturalNumber n2 = this.constructorRef("0");
        assertEquals(n1, n2);
    }

    /**
     * Test for string Constructor for non-zero.
     */
    @Test
    public final void testStringConstructorfor1() {
        NaturalNumber n1 = this.constructorTest("1");
        NaturalNumber n2 = this.constructorRef("1");
        assertEquals(n1, n2);
    }

    /**
     * Test for string Constructor for many digit.
     */
    @Test
    public final void testStringConstructorfor123() {
        NaturalNumber n1 = this.constructorTest("123");
        NaturalNumber n2 = this.constructorRef("123");
        assertEquals(n1, n2);
    }

    /**
     * Test for NN Constructor for zero.
     */
    @Test
    public final void testNNConstructorfor0() {
        NaturalNumber testVal = this.constructorRef(0);
        NaturalNumber n1 = this.constructorTest(testVal);
        NaturalNumber n2 = this.constructorRef(testVal);
        assertEquals(n1, n2);
    }

    /**
     * Test for NN Constructor for non zero.
     */
    @Test
    public final void testNNConstructorfor1() {
        NaturalNumber testVal = this.constructorRef(1);
        NaturalNumber n1 = this.constructorTest(testVal);
        NaturalNumber n2 = this.constructorRef(testVal);
        assertEquals(n1, n2);
    }

    /**
     * Test for NN Constructor for many digit.
     */
    @Test
    public final void testNNConstructorfor123() {
        NaturalNumber testVal = this.constructorRef(123);
        NaturalNumber n1 = this.constructorTest(testVal);
        NaturalNumber n2 = this.constructorRef(testVal);
        assertEquals(n1, n2);
    }

    /**
     * Test for multiplyBy10 on 0.
     */
    @Test
    public final void testMultiplyBy10on0() {
        NaturalNumber s = this.constructorTest();
        NaturalNumber r = this.constructorRef();
        s.multiplyBy10(1);
        r.multiplyBy10(1);
        assertEquals(s, r);
    }

    /**
     * Test for multiplyBy10 on non zero.
     */
    @Test
    public final void testMultiplyBy10on1() {
        NaturalNumber s = this.constructorTest(1);
        NaturalNumber r = this.constructorRef(1);
        s.multiplyBy10(0);
        r.multiplyBy10(0);
        assertEquals(s, r);
    }

    /**
     * Test for multiplyBy10 on many digit.
     */
    @Test
    public final void testMultiplyBy10on123() {
        NaturalNumber s = this.constructorTest(123);
        NaturalNumber r = this.constructorRef(123);
        s.multiplyBy10(0);
        r.multiplyBy10(0);
        assertEquals(s, r);
    }

    /**
     * Test for divideBy10 on zero.
     */
    @Test
    public final void testDivideBy100() {
        NaturalNumber s = this.constructorTest(0);
        NaturalNumber r = this.constructorRef(0);
        int si = s.divideBy10();
        int ri = r.divideBy10();
        assertEquals(s, r);
        assertEquals(si, ri);
    }

    /**
     * Test for divideBy10 on one digit.
     */
    @Test
    public final void testDivideBy101() {
        NaturalNumber s = this.constructorTest(1);
        NaturalNumber r = this.constructorRef(1);
        int si = s.divideBy10();
        int ri = r.divideBy10();
        assertEquals(s, r);
        assertEquals(si, ri);
    }

    /**
     * Test for divideBy10 on many digits.
     */
    @Test
    public final void testDivideBy10123() {
        NaturalNumber s = this.constructorTest(123);
        NaturalNumber r = this.constructorRef(123);
        int si = s.divideBy10();
        int ri = r.divideBy10();
        assertEquals(s, r);
        assertEquals(si, ri);
    }

    /**
     * Test for isZero on zero.
     */
    @Test
    public final void testIsZero() {
        NaturalNumber s = this.constructorTest(0);
        NaturalNumber r = this.constructorRef(0);
        assertEquals(s.isZero(), r.isZero());
    }

    /**
     * Test for isZero on non zero.
     */
    @Test
    public final void testIsZero1() {
        NaturalNumber s = this.constructorTest(1);
        NaturalNumber r = this.constructorRef(1);
        assertEquals(s.isZero(), r.isZero());
    }

}
