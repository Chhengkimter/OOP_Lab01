public class ex1_2 {
    public static void main(String[] args) {
        Print("\\n", "Line break.");
        Print("\\t", "Tabulation.");
        Print("\\'", "Single Quote.");
        Print("\\\"", "Double Quote.");
        Print("\\\\", "\\ Sign.");
        Print("\\\\\\\\", "\\\\ Sign.");
        Print("//", "Line comment.");
        Print("/*... */", "Block comment.");
        System.out.printf("%-15s", "\"\"\"");
        System.out.println();
        System.out.printf("%-15s %s%n", "", "Text block.");
        System.out.printf("%-15s", "\"\"\" ");
    }

    static void Print(String command, String desc) {
        System.out.printf("%-15s %s%n", command, desc);
    }
}
