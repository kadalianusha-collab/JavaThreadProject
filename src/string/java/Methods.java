package string.java;

public class Methods{
    public static void main(String[] args) {

        String str = "  Java Programming  ";

        System.out.println("Length: " + str.length());

        String trimmed = str.trim();
        System.out.println("After trim: " + trimmed);

        System.out.println("Uppercase: " + trimmed.toUpperCase());

        System.out.println("Lowercase: " + trimmed.toLowerCase());

        System.out.println("Substring (0-4): " + trimmed.substring(0, 4));

        System.out.println("Contains 'Java'? " + trimmed.contains("Java"));

        System.out.println("Equals 'Java'? " + trimmed.equals("Java"));

        System.out.println("Replace Java with Python: " +
                trimmed.replace("Java", "Python"));

        System.out.println("Character at index 2: " + trimmed.charAt(2));

        System.out.println("Index of 'P': " + trimmed.indexOf("P"));
    }
}

