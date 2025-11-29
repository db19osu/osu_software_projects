import java.util.Comparator;

import components.map.Map;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * This program generates a set of html files that form a glossary and an index
 * after receiving a text file
 *
 * @author Dhruv Bhumbla
 *
 */
public final class Glossary {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private Glossary() {
    }

    /**
     * Check to make sure if {@code str} is a single word.
     *
     * @param str
     *            input string
     *
     * @return true/false if {@code str} is single word
     *
     */
    public static boolean singleBoolean(String str) {

        //initialize boolean variable
        boolean isSingle = true;

        //if string length less than 1, not single
        if (str.length() < 1) {
            isSingle = false;

            //iterate through string, if space found, not single
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ' ') {
                    isSingle = false;
                }
            }
        }
        //return boolean
        return isSingle;
    }

    /**
     * Check to make sure if {@code str} is a sentence.
     *
     * @param str
     *            input String
     *
     * @return true/false if {@code str is a sentence}
     */
    public static boolean sentenceBoolean(String str) {

        //initialize boolean variable
        boolean sentence = false;

        //if length is less than 1, false
        if (str.length() < 1) {
            sentence = false;

            //iterate through string, if string contains a space, boolean true
            //because it is a sentenc
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ' ') {
                    sentence = true;
                }
            }
        }
        //return boolean
        return sentence;
    }

    /**
     * Input file lines read and converted into a maps as key-value pairs
     *
     * {@code key} as key, {@code value} as value.
     *
     * @param in
     *            the input file reader
     * @param lexicon
     *            output map that retains term-definition pairs
     * @update lexicon
     */
    public static void dataInput(SimpleReader in, Map<String, String> lexicon) {

        //key and value strings initialized
        String key = "";
        String value = "";

        //while loop to iterate through entries until stream ends
        while (!in.atEOS()) {
            String i = in.nextLine();

            //if i is a single word, assign to key
            if (singleBoolean(i)) {
                key = i;

                //if i is a sentence, assign to value
            } else if (sentenceBoolean(i)) {
                value += i;

                //else, add current values to lexicon
            } else {
                lexicon.add(key, value);
                key = "";
                value = "";
            }
        }
        //sort final term into dictionary in case final value is not empty or new
        //loop invariant
        if (key.length() > 0 && value.length() > 0) {
            lexicon.add(key, value);
        }
    }

    /**
     * prints index.html
     *
     * @param strEntries
     *            terms that need to be printed with links
     *
     * @param fileRoute
     *            location of file
     */
    public static void printIndex(Queue<String> strEntries, String fileRoute) {

        //initialize simple writer variable
        SimpleWriter index = new SimpleWriter1L(fileRoute + "/" + "index.html");

        //print title
        index.println("<html>\n<head>\n<title>Glossary</title>\n</head>\n");

        //print index
        index.println("<body>\n<h2>Glossary "
                + "Index</h2>\n<hr />\n<h3>Index</h3>\n<ul>\n");

        //iterates through all the terms and assigns hyperlinks to term's own page
        for (String term : strEntries) {
            index.println(
                    "<li><a href=\"" + term + ".html\">" + term + "</a></li>");
        }

        //close body and index
        index.println("</ul>\n</body>\n</html>\n");
        index.close();
    }

    /**
     * Prints all terms.
     *
     * @param lexicon
     *            Map<String, String> that holds all terms along with
     *            definitions
     * @param fileRoute
     *            where to originate files
     */
    public static void printTerms(Map<String, String> lexicon,
            String fileRoute) {

        //iterate with for loop through each term and create own pages
        for (Map.Pair<String, String> term : lexicon) {

            //initialize simpleWriter variable to write html
            SimpleWriter out = new SimpleWriter1L(
                    fileRoute + "/" + term.key() + ".html");

            //html header which is assigned the key value from data input method
            out.print("<html>\n<head>\n<title>" + term.key()
                    + "</title>\n</head>\n");

            //html body which adds the title in red bold italics
            out.print("<body>\n<h2><b><i><font color=\"red\">" + term.key()
                    + "</font></i></b></h2>\n");

            //have link to return to index
            out.println("<p>Return to <a href=\"index.html\">index</a>.</p>");
            out.print("</body>\n</html>");

            out.close();
        }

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
     * Method used to arrange terms into sorted queque.
     *
     * @param lexicon
     *            list that holds all terms with definition
     *
     * @return A sorted list that holds all terms
     */
    public static Queue<String> sorted(Map<String, String> lexicon) {

        //queque variable initialized to store terms to
        Queue<String> strEntries = new Queue1L<String>();

        //iterate through terms and enqueque terms to strEntries
        for (Map.Pair<String, String> terms : lexicon) {
            strEntries.enqueue(terms.key());
        }

        //sort strEntries alphabetically using Alphabetical class method
        Comparator<String> strCompare = new Alphabetical();
        strEntries.sort(strCompare);

        //return list of entries
        return strEntries;
    }

    /**
     * main method
     *
     * @param args
     *            no need
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        //initialize Map<String, String> variable
        Map<String, String> lexicon = new Map1L<String, String>();

        //ask user input for text file and folder
        out.print("Please enter your .txt file:");
        String fileLabel = in.nextLine();

        out.print("Please enter your folder:");
        String fileRoute = in.nextLine();

        //run data input and print methods
        SimpleReader fileReader = new SimpleReader1L(fileLabel);
        dataInput(fileReader, lexicon);

        //initialize new entries variable
        Queue<String> strEntries = new Queue1L<String>();
        strEntries = sorted(lexicon);

        //print out the index for glossaries along with term pages
        printIndex(strEntries, fileRoute);
        printTerms(lexicon, fileRoute);

        in.close();
        out.close();
    }

}