import java.util.Comparator;

import components.map.Map;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.sortingmachine.SortingMachine;
import components.sortingmachine.SortingMachine2;

/**
 * Creates a tag cloud given a file.
 *
 * @author Angel Paudel
 */
public final class TagCloudGenerator {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private TagCloudGenerator() {
        // no code needed here
    }

    /**
     * used with sorting machine to sort map pairs in abc order.
     *
     */
    private static class Comparator1L
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> a,
                Map.Pair<String, Integer> b) {
            String s1 = a.key();
            String s2 = b.key();
            return s1.compareToIgnoreCase(s2);
        }
    }

    /**
     * used with sorting machine to sort map pairs in decreasing order.
     *
     */
    private static class Comparator2L
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> a,
                Map.Pair<String, Integer> b) {
            Integer i1 = a.value();
            Integer i2 = b.value();
            return i2.compareTo(i1);
        }
    }

    /**
     * Returns the first "word" (maximal length string of characters not in
     * {@code separators}) or "separator string" (maximal length string of
     * characters in {@code separators}) in the given {@code text} starting at
     * the given {@code position}.
     *
     * @param text
     *            the {@code String} from which to get the word or separator
     *            string
     * @param position
     *            the starting index
     * @param separators
     *            the {@code Set} of separator characters
     * @return the first word or separator string found in {@code text} starting
     *         at index {@code position}
     * @requires 0 <= position < |text|
     * @ensures <pre>
     * nextWordOrSeparator =
     *   text[position, position + |nextWordOrSeparator|)  and
     * if entries(text[position, position + 1)) intersection separators = {}
     * then
     *   entries(nextWordOrSeparator) intersection separators = {}  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      intersection separators /= {})
     * else
     *   entries(nextWordOrSeparator) is subset of separators  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      is not subset of separators)
     * </pre>
     */
    private static String nextWordOrSeparator(String text, int position,
            Set<Character> separators) {
        assert text != null : "Violation of: text is not null";
        assert separators != null : "Violation of: separators is not null";
        assert 0 <= position : "Violation of: 0 <= position";
        assert position < text.length() : "Violation of: position < |text|";

        String word = "";
        //if the character at the given position is apart of the separators set
        //then the method will continue creating a string full of separator characters
        //until a character that isn't in the set is selected
        if (separators.contains(text.charAt(position))) {
            word += text.charAt(position);
            int count = position + 1;
            //continues adding characters until one that is not in the set appears
            while (count < text.length()
                    && separators.contains(text.charAt(count))) {
                word += text.charAt(count);
                count++;
            }

        } else {
            word += text.charAt(position);
            int count = position + 1;
            //continues adding characters to the word until a separator does appear
            while (count < text.length()
                    && !separators.contains(text.charAt(count))) {
                word += text.charAt(count);
                count++;
            }
        }
        return word;
    }

    /**
     * Reads lines from the input file that contains words and fills a map with
     * the word as the key and word count as the value.
     *
     * @param fileIn
     *            the input file reader
     * @param wordsAndCount
     *            the map which contains the words and corresponding counts
     * @param separators
     *            the set containing separators used to discern words
     * @update wordsAndCount
     *
     * @return a queue that contains all words
     */
    private static Queue<String> fillMap(SimpleReader fileIn,
            Map<String, Integer> wordsAndCount, Set<Character> separators) {
        //a queue that holds all terms, basically holds all the keys to the map
        Queue<String> words = new Queue1L<>();

        while (!fileIn.atEOS()) {
            //holds each line of the file in a temporary string
            String fileLine = fileIn.nextLine();
            int position = 0;
            //for every word in the line check if it is already in map if it is
            // add to the value count if not add it to map
            while (position < fileLine.length()) {
                //gets the value of each word in the definiton
                String currentWord = nextWordOrSeparator(fileLine, position,
                        separators);
                currentWord = currentWord.toLowerCase();
                //if statement used to avoid adding separators to map
                if (!separators.contains(currentWord.charAt(0))) {
                    //checks to see if the word is already in the map
                    //if it is it changes the count accordingly
                    if (wordsAndCount.hasKey(currentWord)) {
                        Integer tempInt = wordsAndCount.value(currentWord);
                        wordsAndCount.remove(currentWord);
                        wordsAndCount.add(currentWord, tempInt + 1);
                    } else {
                        words.enqueue(currentWord);
                        wordsAndCount.add(currentWord, 1);
                    }
                }
                position = position + currentWord.length();
            }
        }
        return words;
    }

    /**
     * creates a webpage using html by utilizing a map and queue and comparator
     * to sort and count words, then prints a cloud tag based on the count most,
     * frequent words.
     *
     * @param inputFileName
     *            name of input file
     * @param outputFileName
     *            name of the output file
     * @param userN
     *            amount of words in cloud
     */
    private static void createWebpage(String inputFileName,
            String outputFileName, int userN) {
        //below i create a reader in order to read from the given file with all the
        //words
        SimpleReader fileIn = new SimpleReader1L(inputFileName);
        Map<String, Integer> wordsAndCount = new Map1L<String, Integer>();
        //set of separators that will be used to discern different words
        Set<Character> separators = new Set1L<>();
        String separatorstr = "'., ()-_?\"/!@#$%^&*\t1234567890:"
                + ";[]{}+=~`><";
        for (int i = 0; i < separatorstr.length(); i++) {
            separators.add(separatorstr.charAt(i));
        }
        //filling the map with words and their counts
        fillMap(fileIn, wordsAndCount, separators);
        //i use sorting machine below to sort the words depending on count sizes
        Comparator<Map.Pair<String, Integer>> countOrder = new Comparator2L();
        SortingMachine<Map.Pair<String, Integer>> countSort;
        countSort = new SortingMachine2<Map.Pair<String, Integer>>(countOrder);
        int mapSize = wordsAndCount.size();
        //filling sorting machine with pairs
        for (int i = 0; i < mapSize; i++) {
            countSort.add(wordsAndCount.removeAny());
        }
        countSort.changeToExtractionMode();

        //sorting machine used to sort in alphabetical order
        Comparator<Map.Pair<String, Integer>> abcOrder = new Comparator1L();
        SortingMachine<Map.Pair<String, Integer>> abcSort;
        abcSort = new SortingMachine2<Map.Pair<String, Integer>>(abcOrder);

        //I find the max and min values of the top N words with the highest count
        //and i also add to abcsort the first N, so i can put them in alphabetical order
        int max = 0;
        if (countSort.size() > 0) {
            Map.Pair<String, Integer> temp = countSort.removeFirst();
            max = temp.value();
            abcSort.add(temp);
        }
        while (abcSort.size() < userN && countSort.size() > 1) {
            Map.Pair<String, Integer> temp = countSort.removeFirst();
            abcSort.add(temp);
        }
        int min = 0;
        if (countSort.size() > 0) {
            Map.Pair<String, Integer> temp = countSort.removeFirst();
            min = temp.value();
            abcSort.add(temp);
        }
        int oldRange = max - min;
        //now the top N words with the highest counts are in abc sort and sorted
        //alphabetically
        abcSort.changeToExtractionMode();
        //creating a file to output to using path given by user
        SimpleWriter fileOut = new SimpleWriter1L(outputFileName);
        //below is the code for the html file
        fileOut.println("<html>");
        fileOut.println("<head>");
        fileOut.println("<title>Top " + userN + " words in " + inputFileName
                + "</title>");
        fileOut.println("<link href=" + '"' + "doc/tagcloud.css" + '"' + " rel="
                + '"' + "stylesheet" + '"' + " type =" + '"' + "text/css" + '"'
                + ">");
        fileOut.println("</head>");
        fileOut.println("<body>");
        fileOut.println(
                "<h2>Top " + userN + " words in " + inputFileName + "</h2>");
        fileOut.println("<hr>");
        fileOut.println("<div class = \"cdiv\">");
        fileOut.println("<p class = \"cbox\">");
        //outputing top N words tag cloud in html below
        while (abcSort.size() > 0) {
            Map.Pair<String, Integer> temp = abcSort.removeFirst();
            final int maxFont = 48;
            final int minFont = 11;
            final int newRange = maxFont - minFont;
            int tempSize = (((temp.value() - min) * newRange) / oldRange)
                    + minFont;
            String fontSize = "f" + tempSize;
            fileOut.println("<span style=\"cursor:default\" class=\"" + fontSize
                    + "\" title=\"count: " + temp.value() + "\">" + temp.key()
                    + "</span>");
        }
        //ending the html doc
        fileOut.println("</p>");
        fileOut.println("</div>");
        fileOut.println("</body>");
        fileOut.println("</html>");
        fileIn.close();
        fileOut.close();
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments; unused here
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        SimpleReader in = new SimpleReader1L();
        //asks user for file where the words will be taken from.
        out.print("Enter the name of the input file: ");
        String inputFileName = in.nextLine();
        //asks user for file name of the html file creates
        out.println("\nEnter the name of the output file: ");
        String outputFileName = in.nextLine();
        out.println("\nEnter N, number of words included in cloud : ");
        int userN = in.nextInteger();
        createWebpage(inputFileName, outputFileName, userN);
        out.close();
        in.close();

    }

}
