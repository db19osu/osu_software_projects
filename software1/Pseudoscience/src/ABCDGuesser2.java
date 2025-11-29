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
public final class ABCDGuesser2 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private ABCDGuesser2() {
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
     * Calculate the closest answer using the de Jager formula and return an
     * array containing the closest guess and the exponents for a, b, c, and d.
     *
     * @param w
     *            The value of w.
     * @param x
     *            The value of x.
     * @param y
     *            The value of y.
     * @param z
     *            The value of z.
     * @param constant
     *            The constant to be approximated.
     * @return An array where the first element is the closest guess and the
     *         following elements are the exponents for a, b, c, and d.
     */
    private static double[] calculateClosestAnswer(double w, double x, double y,
            double z, double constant) {
        final int three = 3;
        final int four = 4;
        final int five = 5;

        //initializing exponent array
        final double[] deJager = { -5, -4, -3, -2, -1, (double) -1 / 2,
                (double) -1 / 3, (double) -1 / 4, 0, (double) 1 / 4,
                (double) 1 / 3, (double) 1 / 2, 1, 2, 3, 4, 5 };

        // Array to store results
        double[] results = new double[five];
        double guess = 0;
        double closestGuess = 0;

        //iterate through exponent combinations using for loops
        for (int a = 0; a < deJager.length; a++) {
            for (int b = 0; b < deJager.length; b++) {
                for (int c = 0; c < deJager.length; c++) {
                    for (int d = 0; d < deJager.length; d++) {
                        double answer = (Math.pow(w, deJager[a])
                                * Math.pow(x, deJager[b])
                                * Math.pow(y, deJager[c])
                                * Math.pow(z, deJager[d]));

                        double error = Math.abs(constant - answer);

                        if (error < closestGuess) {
                            closestGuess = error;
                            guess = answer;
                            results[0] = deJager[a];
                            results[1] = deJager[b];
                            results[2] = deJager[c];
                            results[three] = deJager[d];
                        }
                    }
                }
            }
        }

        results[four] = guess;

        return results;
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
        final int hundred = 4;
        double closestGuess[];

        double constant = getPositiveDouble(in, out);
        double w = getPositiveDoubleNotOne(in, out);
        double x = getPositiveDoubleNotOne(in, out);
        double y = getPositiveDoubleNotOne(in, out);
        double z = getPositiveDoubleNotOne(in, out);

        //call method to generate array with answers
        closestGuess = calculateClosestAnswer(w, x, y, z, constant);

        //print answers
        out.println("The closest answer utilizing the Jager formula is:");
        out.println(w + "^" + closestGuess[0] + " * " + x + "^"
                + closestGuess[1] + " * " + y + "^" + closestGuess[2] + " * "
                + z + "^" + closestGuess[three] + "=");
        out.println(closestGuess[four]);
        out.println("The relative error is equal to "
                + (((closestGuess[four] - constant) / constant) * hundred)
                + "%");

        in.close();
        out.close();
    }
}
