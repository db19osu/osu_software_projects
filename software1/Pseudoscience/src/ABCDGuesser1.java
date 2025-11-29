import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.utilities.FormatChecker;

/**
 * Ask the user what constant should be approximated and then ask in turn for
 * each of the four personal numbers w, x, y and z. The program should then
 * calculate and report the exponents a, b, c, and d from the de Jager formula
 * as close as possible to the constant, as well as the value of the formula and
 * the relative error of the approximation.
 *
 * @author Dhruv Bhumbla
 *
 */
public final class ABCDGuesser1 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private ABCDGuesser1() {
    }

    /**
     * Repeatedly asks the user for a positive real number until the user enters
     * one. Returns the positive real number.
     *
     * @param in
     *            the input stream
     * @param out
     *            the output stream
     * @return a positive real number entered by the user
     */
    private static double getPositiveDouble(SimpleReader in, SimpleWriter out) {

        //initializes boolean
        boolean value = true;

        double doubleVal = 0;

        while (value) {
            out.println("Input a constant: ");
            String constant = in.nextLine();

            //checks double
            if (FormatChecker.canParseDouble(constant)) {

                doubleVal = Double.parseDouble(constant);

                //break if double is positive
                if (doubleVal > 0) {
                    value = false;
                }

            }
        }
        return doubleVal;
    }

    /**
     * Repeatedly asks the user for a positive real number not equal to 1.0
     * until the user enters one. Returns the positive real number.
     *
     * @param in
     *            the input stream
     * @param out
     *            the output stream
     * @return a positive real number not equal to 1.0 entered by the user
     */
    private static double getPositiveDoubleNotOne(SimpleReader in,
            SimpleWriter out) {
        //initializes boolean
        boolean value = true;
        double doubleVal = 0;
        while (value) {

            out.println("Input a number with personal meaning to you: ");
            String numberMeaning = in.nextLine();

            //check double
            if (FormatChecker.canParseDouble(numberMeaning)) {
                doubleVal = Double.parseDouble(numberMeaning);

                //break loop if double positive and not 1
                if (doubleVal > 0 && doubleVal != 1) {

                    value = false;

                }
            }
        }
        return doubleVal;
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();
        final int three = 3;
        final int four = 4;
        final int hundred = 100;
        double w;
        double x;
        double y;
        double z;
        double constant;

        //initialize variables using methods
        constant = getPositiveDouble(in, out);
        w = getPositiveDoubleNotOne(in, out);
        x = getPositiveDoubleNotOne(in, out);
        y = getPositiveDoubleNotOne(in, out);
        z = getPositiveDoubleNotOne(in, out);

        //initializes deJager array
        final double[] deJager = { -5, -4, -3, -2, -1, (double) -1 / 2,
                (double) -1 / 3, (double) -1 / 4, 0, (double) 1 / 4,
                (double) 1 / 3, (double) 1 / 2, 1, 2, 3, 4, 5 };

        double[] answers = new double[four];

        //iterate through array combinations to get answer
        double guess = 0;
        int a = 0;
        while (a < deJager.length) {
            int b = 0;
            while (b < deJager.length) {
                int c = 0;
                while (c < deJager.length) {
                    int d = 0;
                    while (d < deJager.length) {
                        double answer = (Math.pow(w, deJager[a])
                                * Math.pow(x, deJager[b])
                                * Math.pow(y, deJager[c])
                                * Math.pow(z, deJager[d]));
                        if (Math.abs(constant - answer) < Math
                                .abs(constant - guess)) {
                            guess = answer;
                            answers[0] = a;
                            answers[1] = b;
                            answers[2] = c;
                            answers[three] = d;
                        }
                        d++;
                    }
                    c++;
                }
                b++;
            }
            a++;
        }

        //print answer
        out.println("The closest answer utilizing the Jager formula is:");

        out.println(w + "^" + answers[0] + " * " + x + "^" + answers[1] + " * "
                + y + "^" + answers[2] + " * " + z + "^" + answers[three]
                + "=");

        out.println(guess);

        //calculate and print relative error
        out.println("The relative error is equal to "
                + (((guess - constant) / constant) * hundred) + "%");

        in.close();
        out.close();

    }

}
