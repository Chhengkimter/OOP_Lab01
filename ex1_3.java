import java.util.regex.Pattern;

public class ex1_3 {
    public static void main(String[] args) {

        System.out.println("Pattern A:");
        int rows = 10;
        for (int i = 0; i < rows; i++) {
            // Print leading spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            // Print asterisks
            for (int j = 0; j < 2 * (rows - i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Pattern B:");
        int rowsB  = 15;
        for (int i = 0; i < rowsB; i++) {
            if (i==0 || i==rowsB-1) {
                System.out.println("*".repeat(20));
            } else {
                System.out.println("*" + " ".repeat(18) + "*");
            }
        }
        System.out.println();

        System.out.println("Pattern C:");
        int rowsC = 5;
        int i = 0;
        for (int j = 1; j <= rowsC; j++) {
            System.err.println((i + j) + " " + (i+j+1) +  " " + (i+j+2) + " " + (i+j+3) + " " + (i+j+4));
        }
    }
}