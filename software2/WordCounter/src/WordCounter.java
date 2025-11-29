import java.util.Comparator;

import components.map.Map;
import components.map.Map.Pair;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * This program takes a text file as input and returns a html file as output.
 * The HTML file contains a table of all the words alphabetically listed.
 *
 * @author Dhruv Bhumbla
 *
 */
public final class WordCounter {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private WordCounter() {
    }

    /**
     * Makes a HTML table containing the words and number of occurences
     *
     * @param outputFile
     *            output text file
     * @param words
     *            the {@code Map} containing all the words and its occurrences
     *            in the input text file
     * @param newQueue
     *            the {@code Queue} containing the {@code words} 's keys
     * @param inputFile
     *            input text file
     * @clears {@code newQueue}, {@code words}
     *
     */
    public static void html(SimpleWriter outputFile, Map<String, Integer> words,
            Queue<String> newQueue, SimpleReader inputFile) {
        assert words != null : "Violation of: words is not null";
        assert newQueue != null : "Violation of: newQueue is not null";
        assert outputFile.isOpen() : "Violation of: outputFile is open";
        assert inputFile.isOpen() : "Violation of: inputFile is open";

        outputFile.println("<html>");
        outputFile.println("<head>");
        outputFile.println(
                "<title>Words count in " + inputFile.name() + "</title>");
        outputFile.println("<body>");
        outputFile.println("<h2>Word count in " + inputFile.name() + "</h2>");
        outputFile.println("<hr />");
        //Start of Table
        outputFile.println("<table border=\"1\">");
        outputFile.println("<tr>");
        outputFile.println("<th>Words</th>");
        outputFile.println("<th>Counts</th>");
        outputFile.println("</tr>");
        //Loops through map, writing keys and their values
        while (words.iterator().hasNext()) {
            Pair<String, Integer> temporaryPair = words
                    .remove(newQueue.dequeue());
            outputFile.println("<tr>");
            outputFile.println("<td>" + temporaryPair.key() + "</td>");
            outputFile.println("<td>" + temporaryPair.value() + "</td>");
            outputFile.println("</tr>");
        }
        outputFile.println("</table>");
        outputFile.println("</body>");
        outputFile.println("</html>");

    }

    private static class Alphabetical implements Comparator<String> {

        /**
         * compares string length.
         *
         * @param str1
         *            first string
         *
         * @param str2
         *            second string
         *
         * @return positive if str 1 is bigger, negative if str 2 is bigger, 0
         *         if they are equal
         *
         */

        @Override
        public int compare(String str1, String str2) {

            //if string 1 greater, return 1
            if (str1.compareTo(str2) > 0) {
                return 1;

                //if string 2 greater, return -1
            } else if (str1.compareTo(str2) < 0) {
                return -1;

                //if equal, return 0
            } else {
                return 0;

            }
        }
    }

    /**
     * Extracts the next word or separator string from the given text starting
     * at the specified index.
     *
     * @param text
     * @param position
     * @param separators
     *            a set of characters considered as separators
     * @return the next word or separator string found in the text starting at
     *         the given position
     * @requires {@code 0 <= position < text.length()} </pre>
     */
    private static String extractNextWordOrSeparator(String text,
            int startPosition, Set<Character> separators) {
        assert text != null : "Violation of: text is not null";
        assert separators != null : "Violation of: separators is not null";
        assert 0 <= startPosition && startPosition < text
                .length() : "Violation of: valid startPosition";

        int currentIndex = startPosition;
        boolean isSeparator = separators.contains(text.charAt(startPosition));

        while (currentIndex < text.length() && separators
                .contains(text.charAt(currentIndex)) == isSeparator) {
            currentIndex++;
        }

        return text.substring(startPosition, currentIndex);
    }

    /**
     * Processes the input text file using {@code SimpleReader} and records each
     * word's occurrences in a {@code Map}.
     *
     * @param inFile
     *            the input text file ({@code SimpleReader})
     * @updates {@code wordCounts} </pre>
     */
    public static void process(SimpleReader inFile,
            Map<String, Integer> words) {
        assert inFile.isOpen() : "Violation of: inFile is open";
        assert words != null : "Violation of: wordCounts is not null";

        words.clear();

        Set<Character> separators = new Set1L<>();
        // Define characters that are considered separators
        String separatorCharacters = " \t,.-;'/\"@#$%&()";

        // Process each line in the input file
        while (!inFile.atEOS()) {
            String line = inFile.nextLine();

            // Process each word or separator in the line
            int position = 0;
            while (position < line.length()) {
                String token = extractNextWordOrSeparator(line, position,
                        separators);

                // Check if the token is a word and not a separator
                if (!separators.contains(token.charAt(0))) {
                    // Update word count in the map
                    words.put(token, words.getOrDefault(token, 0) + 1);
                }

                // Move to the next position
                position += token.length();
            }
        }
    }

    /**
     * Processing through the input textFile and puts it into a Map.
     *
     * @param inFile
     *            the input text file
     * @param words
     *            the {@code Map} containing all the words and its occurrences
     * @updates {@code words}
     */
    public static void sort(Map<String, Integer> words,
            Comparator<String> order, Queue<String> sortedQueue) {
        assert words != null : "Violation of: words is not null";
        assert order != null : "Violation of: order is not null";
        assert sortedQueue != null : "Violation of: sortedQueue is not null";

        // Temporary map to store words during sorting
        Map<String, Integer> tempMap = words.newInstance();
        // Clearing the provided queue to store sorted keys
        sortedQueue.clear();

        // Transfer all words to the temporary map and sortedQueue
        while (words.size() > 0) {
            Pair<String, Integer> pair = words.removeAny();
            tempMap.add(pair.key(), pair.value());
            sortedQueue.enqueue(pair.key());
        }

        // Sorting the queue
        sortedQueue.sort(order);

        // Re-adding words to the original map in sorted order
        while (sortedQueue.length() > 0) {
            String key = sortedQueue.dequeue();
            Integer value = tempMap.value(key);
            words.add(key, value);
        }
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        SimpleReader in = new SimpleReader1L();

        Map<String, Integer> words = new Map1L<String, Integer>();
        Comparator<String> order = new Alphabetical();
        Queue<String> newQueue = new Queue1L<String>();

        out.println("Enter the name of the input file: ");
        SimpleReader inputFile = new SimpleReader1L("data/" + in.nextLine());

        out.println("Enter name of the output file: ");
        SimpleWriter outputFile = new SimpleWriter1L("data/" + in.nextLine());

        process(inputFile, words);
        sort(words, order, newQueue);
        html(outputFile, words, newQueue, inputFile);

        in.close();
        out.close();
        inputFile.close();
        outputFile.close();

    }

}
