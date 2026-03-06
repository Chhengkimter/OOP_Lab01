public class ex1_5 {
    public static void main(String[] args) {

        System.out.println("A");
        String text = "This is my home country";
        int length = text.length();
        System.out.println("Length of text: " + length);
        System.out.println();

        System.out.println("B");
        String text2 = "I love my little country";
        String cutText = text2.substring(7);
        System.out.println("Result: " + cutText);
        System.out.println();

        System.out.println("C");
        String text3 = "Hi Students!";
        System.out.println("Index of 'i': " + text3.indexOf("i"));
        System.out.println("Index of 'u': " + text3.indexOf("u"));
        System.out.println("Index of 'e': " + text3.indexOf("e"));
        System.out.println();

        System.out.println("D");
        String text4 = "Hi Students!";
        String text5 = "Students!";
        String text6 = "Hi Students!";
        System.out.println("text4 is equal to text5: " + text4.equals(text5));
        System.out.println("text4 is equal to text6: " + text4.equals(text6));
        System.out.println();

        System.out.println("E");
        String text7 = "Students";
        String text8 = "Teacher";
        System.out.println("Text4 contains text7: " + text4.contains(text7));
        System.out.println("Text4 contains text8: " + text4.contains(text8));
    }
}
