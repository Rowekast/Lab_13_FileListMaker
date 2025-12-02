import java.util.Scanner;

public class SafeInput {
    /**
     * Get a non-zero length string from the user
     *
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return a non-empty String
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {

            System.out.print(prompt);
            retString = pipe.nextLine();
            if (retString.isEmpty()) {
                System.out.println("You must enter at least one character.");
            }
        } while (retString.isEmpty());
        return retString;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return the integer entered by the user
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean done = false;
        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                done = true;
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retInt;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return the integer entered by the user
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean done = false;
        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                done = true;
            } else {
                System.out.println("You must enter an integer");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retDouble;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param low    the minimum acceptable integer (inclusive)
     * @param high   the maximum acceptable integer (inclusive)
     * @return the integer entered by the user between low and high
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean done = false;
        do {
            System.out.print(prompt + " [ " + low + " - " + high + " ] : ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                if (retInt >= low && retInt <= high) {
                    done = true;
                } else {
                    System.out.println("You must enter an integer between " + low + " and " + high);
                }
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retInt;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param low    the minimum acceptable double (inclusive)
     * @param high   the maximum acceptable double (inclusive)
     * @return the double entered by the user between low and high
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        int retDouble = 0;
        boolean done = false;
        do {
            System.out.print(prompt + " [ " + low + " - " + high + " ] : ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextInt();
                if (retDouble >= low && retDouble <= high) {
                    done = true;
                } else {
                    System.out.println("You must enter an integer between " + low + " and " + high);
                }
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retDouble;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return true if the user enters Y, false if the user enters N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;
        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter Y or N.");
            }
        } while (!done);
        return retVal;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param regex  the regular expression the input must match
     * @return the string entered by the user that matches the regex
     */
    public static String getRegexString(Scanner pipe, String prompt, String regex) {
        String retString = "";
        boolean done = false;
        do {
            System.out.print(prompt + "[" + regex + "]: ");
            retString = pipe.nextLine();
            if (retString.matches(regex)) {
                done = true;
            } else {
                System.out.println("You must enter a string that matches the pattern: " + regex + " Please try again.");
            }
        } while (!done);
        return retString;
    }
    /**
     * @param msg the message to be displayed in the pretty header
     * @return the formatted header string
     */
    public static String prettyHeader(String msg) {
        if (msg == null) msg = "";
        int totalWidth = 60;
        int endStars = 3;
        int innerWidth = totalWidth - (endStars * 2);

        if (msg.length() > innerWidth) {
            msg = msg.substring(0, innerWidth);
        }

        for (int i = 0; i < totalWidth; i++) {
            System.out.print('*');
        }
        System.out.println();

        int spaceTotal = innerWidth - msg.length();
        int leftSpaces = spaceTotal / 2;
        int rightSpaces = spaceTotal - leftSpaces;

        for (int i = 0; i < endStars; i++) System.out.print('*');
        for (int i = 0; i < leftSpaces; i++) System.out.print(' ');
        System.out.print(msg);
        for (int i = 0; i < rightSpaces; i++) System.out.print(' ');
        for (int i = 0; i < endStars; i++) System.out.print('*');
        System.out.println();

        for (int i = 0; i < totalWidth; i++) {
            System.out.print('*');
        }
        System.out.println();
        return msg;
    }

}