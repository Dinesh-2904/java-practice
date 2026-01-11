public class Strings {
    public static void main(String[] args) {
        String text = "Hello World";

        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Substring (0-5): " + text.substring(0, 5));
        System.out.println("Replace: " + text.replace("World", "Java"));
    }
}
