import java.util.Scanner;

public class SafeInput
{
    /**
     * Get a non-zero length string from the user
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to enter
     * @return - a non-empty String
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do{
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
            if(retString.isEmpty())
            {
                System.out.println("You must enter at least one character. Please try again.");
            }

        }while(retString.isEmpty());

        return retString;
    }

    /**
     *
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to enter
     * @return - any integer
     */
    public static int getInt(Scanner pipe, String prompt)
    {

        int retInt = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextLine())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newLine from the buffer
                done = true;
            }
            else // Not a number
            {
                trash =  pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        }while (!done);

        return retInt;

    }

    /**
     * get any double from user
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to enter
     * @return - any double
     */
    public static double getDouble(Scanner pipe, String prompt)
    {

        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the newLine from the buffer
                done = true;
            }
            else // Not a number
            {
                trash =  pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        }while (!done);

        return retVal;

    }

    /**
     * get an integer within a specified range
     *
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the new user to indicate what to enter
     * @param low - low end of the range (inclusive)
     * @param high - high end of the range (inclusive)
     * @return - an integer within the specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + "-" + high + "] : ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newLine from the buffer
                if (retVal < low || retVal > high)
                {
                    System.out.println("Your input is out of range. Please try again.");
                } else
                {
                    done = true;
                }
            } else // Not a number
            {
                trash =  pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;

    }

    /**
     * get a double within a specified range
     *
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the new user to indicate what to enter
     * @param low - low end of the range (inclusive)
     * @param high - high end of the range (inclusive)
     * @return - an integer within the specified range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + "-" + high + "] : ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the newLine from the buffer
                if (retVal < low || retVal > high)
                {
                    System.out.println("Your input is out of range. Please try again.");
                } else
                {
                    done = true;
                }
            } else // Not a number
            {
                trash =  pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;

    }

    /**
     * get a yes/no confirmation from user
     *
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to enter
     * @return - true for Y/y, false for N/n
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do{
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter Y or N. Please try again.");
            }
        } while (!done);

        return retVal;
    }

    /**
     * get a string that matches the provided regular expression
     *
     * @param pipe - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to enter and the RegEx
     * @param regEx - the regular expression the input must match
     * @return - a string that matches the provided regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + regEx +"]: ");
            retString = pipe.nextLine();
            if (retString.matches(regEx)) {
                done = true;
            } else {
                System.out.println("Your input does not match the required format: " + regEx + ". Please try again.");
            }
        }  while (!done);

        return retString;

    }

    public static void prettyHeader(String msg) {
        int totalWidth = 60;   // total width of each line
        int borderStars = 3;   // stars on each end of the message line


        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();


        System.out.print("***"); // left border

        int spacesForMessage = totalWidth - (2 * borderStars) - msg.length();
        int spacesBefore = spacesForMessage / 2;
        int spacesAfter = spacesForMessage - spacesBefore;


        for (int i = 0; i < spacesBefore; i++) {
            System.out.print(" ");
        }

        // Print message
        System.out.print(msg);


        for (int i = 0; i < spacesAfter; i++) {
            System.out.print(" ");
        }

        System.out.println("***"); // right border

        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

}