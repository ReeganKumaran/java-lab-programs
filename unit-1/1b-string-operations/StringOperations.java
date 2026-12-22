public class StringOperations {
    public static void main(String[] args) {
        String s1 = " Hello Java ";
        String s2 = "hello";
        // Results are shown in quotes so that leading and trailing spaces are visible
        System.out.println("String Operations");
        System.out.println("s1 = \"" + s1 + "\", s2 = \"" + s2 + "\"\n");
        System.out.println("Length of s1: " + s1.length());
        System.out.println("Trimmed: \"" + s1.trim() + "\"");
        System.out.println("Uppercase: \"" + s1.toUpperCase() + "\"");
        System.out.println("Lowercase: \"" + s1.toLowerCase() + "\"");
        System.out.println("Char at 1: '" + s1.charAt(1) + "'");
        System.out.println("Substring (1 to 5, end not included): \"" + s1.substring(1, 5) + "\"");
        String firstWord = s1.trim().split("\\s+")[0];
        System.out.println("\"" + firstWord + "\" equals s2: " + firstWord.equals(s2));
        System.out.println("\"" + firstWord + "\" equals s2 ignoring case: " + firstWord.equalsIgnoreCase(s2));
        System.out.println("Contains 'Java': " + s1.contains("Java"));
        System.out.println("Replace 'a' with 'x': \"" + s1.replace('a', 'x') + "\"");
        System.out.println("Split by spaces:");
        for (String word : s1.trim().split("\\s+")) {
            System.out.println("  " + word);
        }
    }
}
