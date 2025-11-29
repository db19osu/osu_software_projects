import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * This program takes a number from the user and calculates its square root
 * through Newtonian iteration.
 *
 * @author Dhruv Bhumbla
 *
 */
public final class Newton3 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Newton3() {
    }

    /**
     * Computes estimate of square root of x to within relative error 0.01%.
     *
     * @param x
     *            positive number to compute square root of
     * @param percentErr
     *            percent error for the method
     * @return estimate of square root
     */
    private static double sqrt(double x, double percentErr) {
        //guess is initialized to value of x
        double guess = x;

        //iterated until answer is under percent error
        while (Math
                .abs(((guess * guess) - x) / x) > (percentErr * percentErr)) {
            guess = ((guess + (x / guess)) / 2);
        }

        //adds exception for x

        if (x == 0) {
            guess = 0;
        }

        //answer is returned
        return guess;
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
        double rootSquared = 0.0;
        double root = 0.0;
        double percentErr = 0.0;

        //asking user for input and initializing to boolean

        out.println("Do you wish to calculate a square root? (y/n)");
        String input = in.nextLine();
        boolean answer = input.equalsIgnoreCase("y");

        //if statement to call method

        if (answer) {
            out.println(
                    "What number would you like to calculate a square root of?");
            rootSquared = in.nextDouble();

            //prompting user for percent error
            out.println("what percent error would you like?");
            percentErr = in.nextDouble();

            //method used to calculate root through iteration
            root = sqrt(rootSquared, percentErr);

            out.println("The square root of " + rootSquared + " is " + root);

        } else { //else program ends
            out.println("Next time!");
        }

        //close input and output streams
        in.close();
        out.close();
    }

}
