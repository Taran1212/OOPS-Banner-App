import java.util.*;

public class uc2 {
    public static void main(String[] args) {

        String[] O = {
                "  *****  ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "  *****  "
        };

        String[] O2 = {
                "  *****  ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "  *****  "
        };

        String[] P = {
                "*******  ",
                "**    ** ",
                "**    ** ",
                "*******  ",
                "**       ",
                "**       ",
                "**       "
        };

        String[] S = {
                " ******  ",
                "**       ",
                "**       ",
                " ******  ",
                "       **",
                "       **",
                " ******  "
        };

        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(" ",
                    O[i],
                    O2[i],
                    P[i],
                    S[i]
            );
        }

        System.out.println(String.join("\n", banner));
    }
}
