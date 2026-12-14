/**
 * A program to allow students to try out different
 * String methods.
 *
 * Code adapted from work by Laurie White for the College Board.
 *
 * Milind Tuladhar
 * December 3rd
 */
public class StringExplorer
{
    public static void main(String[] args)
    {
        String sample = "The quick brown fox jumped over the lazy dog.";
        System.out.println("sample = " + sample);
        System.out.println();

        // Demonstrate the indexOf method.
        int position = sample.indexOf("quick");
        System.out.println("sample.indexOf(\"quick\") = " + position);

        int notFoundPos = sample.indexOf("slow");
        System.out.println("sample.indexOf(\"slow\") = " + notFoundPos);

        position = sample.indexOf("o");
        System.out.println("sample.indexOf(\"o\") = " + position);
        position = sample.indexOf("o", position + 1);
        System.out.println("sample.indexOf(\"o\", position + 1) = " + position);

        System.out.println();

        // Demonstrate the toLowerCase method.
        String lowerCase = sample.toLowerCase();
        System.out.println("sample.toLowerCase() = " + lowerCase);
        System.out.println("After toLowerCase(), sample = " + sample);
        System.out.println();

        boolean isEqual = sample.equals(sample.toLowerCase());
        System.out.println("sample.equals(sample.toLowerCase()) = " + isEqual);

        // Use a new phrase with spaces at the beginning and end.
        sample = "    Learning Java is interesting    ";

        // Demonstrate trim().
        String trimmed = sample.trim();
        System.out.println("sample.trim() = " + trimmed);

        // Demonstrate length().
        System.out.println("sample.length() = " + sample.length());
        System.out.println("trimmed.length() = " + trimmed.length());

        // Demonstrate indexOf() with one parameter.
        position = trimmed.indexOf("Java");
        System.out.println("trimmed.indexOf(\"Java\") = " + position);

        // Demonstrate indexOf() with two parameters.
        position = trimmed.indexOf("i", 10);
        System.out.println("trimmed.indexOf(\"i\", 10) = " + position);

        // Demonstrate substring() with one parameter.
        String part1 = trimmed.substring(9);
        System.out.println("trimmed.substring(9) = " + part1);

        // Demonstrate substring() with two parameters.
        String part2 = trimmed.substring(9, 13);
        System.out.println("trimmed.substring(9, 13) = " + part2);

        // Demonstrate compareTo().
        int comparison = "Apple".compareTo("Banana");
        System.out.println("\"Apple\".compareTo(\"Banana\") = " + comparison);

        // Demonstrate another String method: contains().
        boolean hasJava = trimmed.contains("Java");
        System.out.println("trimmed.contains(\"Java\") = " + hasJava);
    }
}
