import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public class StringReassemblyTest {

    /*
     * tests of combination
     */
    @Test
    public void combinationTest1() {
        String str = StringReassembly.combination("abcde", "defgh", 2);
        assertEquals("abcdefgh", str);
    }

    @Test
    public void combinationTest2() {
        String str = StringReassembly.combination("123456", "1234567890", 6);
        assertEquals("1234567890", str);
    }

    /*
     * tests of addToSetAvoidingSubstrings
     */
    @Test
    public void testAddToSetAvoidingSubstrings1() {
        Set<String> strSet = new Set1L<>();
        strSet.add("um");
        strSet.add("yo");
        strSet.add("what");
        String str = "what";
        Set<String> expect = new Set1L<>();
        expect.add("um");
        expect.add("yo");
        expect.add("what");
        StringReassembly.addToSetAvoidingSubstrings(strSet, str);
        assertEquals(expect, strSet);
    }

    @Test
    public void testAddToSetAvoidingSubstrings2() {
        Set<String> strSet = new Set1L<>();
        strSet.add("bottle");
        strSet.add("kitkats");
        strSet.add("chairs");
        String str = "chair";
        Set<String> expect = new Set1L<>();
        expect.add("bottle");
        expect.add("kitkats");
        expect.add("chairs");
        StringReassembly.addToSetAvoidingSubstrings(strSet, str);
        assertEquals(expect, strSet);
    }

    /*
     * tests of printWithLineSeparators
     */
    @Test
    public void testPrintWithLineSeparators1() {
        SimpleWriter out = new SimpleWriter1L("testoutput.txt");
        SimpleReader in = new SimpleReader1L("testoutput.txt");
        String text = "test 5~6 7 8~chair";
        String expect = "test 5" + "\n" + "6 7 8" + "\n" + "chair";
        StringReassembly.printWithLineSeparators(text, out);
        String test = in.nextLine();
        String test2 = in.nextLine();
        String test3 = in.nextLine();
        in.close();
        out.close();
        assertEquals(expect, test + "\n" + test2 + "\n" + test3);
    }

    @Test
    public void testPrintWithLineSeparators2() {
        SimpleWriter out = new SimpleWriter1L("testoutput.txt");
        SimpleReader in = new SimpleReader1L("testoutput.txt");
        String text = "5 6 7 8test~chair";
        String expect = "5 6 7 8test" + "\n" + "chair";
        StringReassembly.printWithLineSeparators(text, out);
        String test = in.nextLine();
        String test2 = in.nextLine();
        in.close();
        out.close();
        assertEquals(expect, test + "\n" + test2);
    }

    @Test
    public void testPrintWithLineSeparators3() {
        SimpleWriter out = new SimpleWriter1L("testoutput.txt");
        SimpleReader in = new SimpleReader1L("testoutput.txt");
        String text = "my~name is~Dhruv";
        String expect = "my" + "\n" + "name is" + "\n" + "Dhruv";
        StringReassembly.printWithLineSeparators(text, out);
        String test = in.nextLine();
        String test2 = in.nextLine();
        String test3 = in.nextLine();
        in.close();
        out.close();
        assertEquals(expect, test + "\n" + test2 + "\n" + test3);
    }

    /*
     * tests of linesFromInput
     */

    @Test
    public void linesFromInputTest1() {
        Set<String> expected = new Set1L<>();
        expected.add("Bucks -- Beat");
        expected.add("Go Bucks");
        expected.add("o Bucks -- B");
        expected.add("Beat Mich");
        expected.add("ichigan~");
        expected.add("Bucks");
        expected.add("Michigan~");

        SimpleReader input = new SimpleReader1L("data/cheers.txt");
        Set<String> strSet = StringReassembly.linesFromInput(input);
        assertEquals(expected, strSet);
    }

}