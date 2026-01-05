import java.util.*;

public class uc3 {
    public static void main(String[] args) {
        System.out.println("OOPS");

        String oPattern[] = getOPattern();
        String pPattern[] = getPPattern();
        String sPattern[] = getSPattern();

        String list[] = new String[oPattern.length];

        for(int i = 0; i < list.length; i++){
            list[i] = String.join(" ",oPattern[i],oPattern[i],pPattern[i],sPattern[i]);
        }
        
        printPattern(list);
    }

    public static String[] getOPattern(){
        return new String[]{
                "  ***  ",
                " ** ** ",
                "**   **",
                "**   **",
                "**   **",
                " ** ** ",
                "  ***  "
        };
    }

    public static String[] getPPattern(){
        return new String[]{
                "****** ",
                "**   **",
                "**   **",
                "****** ",
                "**     ",
                "**     ",
                "**     "
        };
        
    }

    public static String[] getSPattern(){
        return new String[]{
                " ***** ",
                "**     ",
                "**     ",
                " ***** ",
                "     **",
                "     **",
                " ***** "
        };
        
    }
    


    public static void printPattern(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
