public class ex1_4 {
    public static void main(String[] args) {

        System.out.println("Table A:");
        String str = "|";
        System.out.print("       |");
        for (int j = 0; j < 10; j++) {
            System.out.printf("%6d %s", j+1, str);
            if(j==9) {
                System.out.println();
                System.out.println("-".repeat(88));
            } 
        }
        for (int i = 0; i < 5; i++) {
            System.out.printf("%6d %s", i+1, str);
            for (int j = 0; j < 10; j++) {
                System.out.printf("%6d %s", (i+1)*(j+1), str);
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Table B:");
        System.out.println("+" + "-".repeat(10) + "+" + "-".repeat(10) + "+" + "-".repeat(15) + "+" + "-".repeat(5) + "+");
        System.out.print("|" + "Country" + "   |" + "Name" + "      |" + "Profession" + "     |" + "Age" + "  |");
        System.out.println();
        System.out.println("+" + "-".repeat(10) + "+" + "-".repeat(10) + "+" + "-".repeat(15) + "+" + "-".repeat(5) + "+");

        String[][] data = {
            {"Korea", "Kimter", "Student", "20"},
            {"USA", "John", "Developer", "30"},
            {"Japan", "Sakura", "Designer", "25"},
            {"Germany", "Hans", "Engineer", "35"},
        };
        for (String[] row : data) {
            System.out.printf("|%-10s|%-10s|%-15s|%-5s|%n", row[0], row[1], row[2], row[3]);
        }
        System.out.println("+" + "-".repeat(10) + "+" + "-".repeat(10) + "+" + "-".repeat(15) + "+" + "-".repeat(5) + "+");
    }
}
