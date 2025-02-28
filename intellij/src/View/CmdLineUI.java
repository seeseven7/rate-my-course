package View;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;


public class CmdLineUI {
    private final Scanner iscanner = new Scanner(System.in);
    private final PrintStream ostream = System.out;


    public CmdLineUI() { }



    /**
     * Reads a string from the user.
     *
     * @return the string read
     */
    private String readInputString() { return this.iscanner.nextLine().toLowerCase(Locale.ROOT); }


}
