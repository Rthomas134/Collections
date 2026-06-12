import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/*
 * Name: Raquel Thomas
 * Course: COP3330C
 * Date: 02/22/2026

 * CollectionsAssignment
 *
 * PURPOSE:
 * This program demonstrates the use of the Java Collections Framework
 * and the Collection interface by storing, manipulating, and analyzing
 * a list of user-entered words.
 *
 * The program allows the user to enter eight unique words, then performs
 * various operations including sorting, custom sorting, shuffling,
 * searching, reversing, counting frequency, and converting between
 * lists and arrays.
 */
public class CollectionsAssignment {

    /*
     * MAIN METHOD
     *
     * PURPOSE:
     * Controls the entire execution of the program.
     * Handles user input, performs all list operations,
     * and displays results.
     *
     * PARAMETERS:
     * args - command line arguments (not used)
     *
     * RETURNS:
     * Nothing (void)
     */
    public static void main(String[] args) {

        // Scanner used to collect input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Create an ArrayList to store user-entered words
        List<String> words = new ArrayList<>();

        System.out.println("Enter 8 single-word entries (duplicates NOT allowed, ignoring case).");

        /*
         * LOOP PURPOSE:
         * Continue asking for input until exactly 8 valid unique words
         * have been entered by the user.
         */
        while (words.size() < 8) {

            System.out.print("Word " + (words.size() + 1) + "/8: ");

            // Read user input and remove extra spaces
            String input = scanner.nextLine().trim();

            /*
             * CONDITIONAL PURPOSE:
             * Ensure user enters only ONE word and not blank input.
             */
            if (input.isEmpty() || input.contains(" ")) {
                System.out.println("Please enter ONE word (no spaces). Try again.");
                continue; // restart loop
            }

            /*
             * CONDITIONAL PURPOSE:
             * Prevent duplicate entries ignoring letter case.
             */
            if (containsIgnoreCase(words, input)) {
                System.out.println("Duplicate detected (ignoring case). Try a different word.");
                continue;
            }

            // Add valid word to list
            words.add(input);
        }

        // Print original list and statistics
        printListWithStats(words);

        /*
         * SORT PURPOSE:
         * Sort list alphabetically ignoring case using Collections.sort.
         */
        System.out.println("\n===== SORTED (Collections.sort - A→Z) =====");
        Collections.sort(words, String.CASE_INSENSITIVE_ORDER);
        printList(words);

        /*
         * CUSTOM SORT PURPOSE:
         * Sort by word length from longest to shortest.
         * If two words are equal length, sort alphabetically.
         */
        System.out.println("\n===== SORTED BY CHARACTER LENGTH (Longest→Shortest) =====");
        Collections.sort(words, new Comparator<String>() {
            public int compare(String a, String b) {

                // Compare word lengths (descending)
                int lenCompare = Integer.compare(b.length(), a.length());

                // If lengths differ, return result
                if (lenCompare != 0) return lenCompare;

                // If same length, compare alphabetically
                return a.compareToIgnoreCase(b);
            }
        });
        printList(words);

        /*
         * SHUFFLE PURPOSE:
         * Randomly rearrange elements in the list.
         */
        System.out.println("\n===== SHUFFLED (Collections.shuffle) =====");
        Collections.shuffle(words);
        printList(words);

        /*
         * SEARCH PURPOSE:
         * Ask user for a word and find its location ignoring case.
         */
        System.out.print("\nEnter a word to search for: ");
        String target = scanner.nextLine().trim();

        int foundIndex = indexOfIgnoreCase(words, target);

        if (foundIndex >= 0) {
            System.out.println(
                    "Found \"" + target + "\" at index " + foundIndex +
                            " (0-based), position " + (foundIndex + 1) + " (1-based)."
            );
        } else {
            System.out.println("\"" + target + "\" was NOT found in the list.");
        }

        /*
         * EXTRA COLLECTIONS METHOD #1
         * Reverse list order.
         */
        System.out.println("\n===== EXTRA OPERATION: REVERSE =====");
        Collections.reverse(words);
        printList(words);

        /*
         * EXTRA COLLECTIONS METHOD #2
         * Count frequency of first element.
         */
        if (!words.isEmpty()) {
            String sample = words.get(0);
            int freq = Collections.frequency(words, sample);

            System.out.println("\n===== EXTRA OPERATION: FREQUENCY =====");
            System.out.println("Frequency of \"" + sample + "\": " + freq);
        }

        /*
         * CONVERSION PURPOSE:
         * Convert list to array.
         */
        System.out.println("\n===== LIST → ARRAY =====");
        String[] wordsArray = words.toArray(new String[0]);
        printArray(wordsArray);

        /*
         * CONVERSION PURPOSE:
         * Convert array back to list.
         */
        System.out.println("\n===== ARRAY → LIST =====");
        List<String> wordsListAgain = new ArrayList<>(Arrays.asList(wordsArray));
        printList(wordsListAgain);

        scanner.close();
    }

    /*
     * METHOD: containsIgnoreCase
     * PURPOSE: Check if list already contains a word ignoring case.
     * PARAMETERS: list - list to search
     *             value - word to check
     * RETURNS: true if found, false otherwise
     */
    private static boolean containsIgnoreCase(List<String> list, String value) {
        for (String item : list) {
            if (item.equalsIgnoreCase(value)) return true;
        }
        return false;
    }

    /*
     * METHOD: indexOfIgnoreCase
     * PURPOSE: Find index of word ignoring case.
     * RETURNS: index if found, -1 if not found
     */
    private static int indexOfIgnoreCase(List<String> list, String value) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(value)) return i;
        }
        return -1;
    }

    /*
     * METHOD: printListWithStats
     * PURPOSE: Print list and display statistics.
     */
    private static void printListWithStats(List<String> list) {
        System.out.println("\n===== ORIGINAL LIST =====");
        printList(list);

        System.out.println("Total entries: " + list.size());

        String longest = getLongest(list);
        String shortest = getShortest(list);

        System.out.println("Longest: " + longest);
        System.out.println("Shortest: " + shortest);
    }

    /*
     * METHOD: getLongest
     * PURPOSE: Find longest word in list.
     */
    private static String getLongest(List<String> list) {
        String longest = list.get(0);
        for (String s : list) {
            if (s.length() > longest.length()) longest = s;
        }
        return longest;
    }

    /*
     * METHOD: getShortest
     * PURPOSE: Find shortest word in list.
     */
    private static String getShortest(List<String> list) {
        String shortest = list.get(0);
        for (String s : list) {
            if (s.length() < shortest.length()) shortest = s;
        }
        return shortest;
    }

    /*
     * METHOD: printList
     * PURPOSE: Print each element using enhanced for loop.
     */
    private static void printList(List<String> list) {
        for (String word : list) {
            System.out.println(word);
        }
    }

    /*
     * METHOD: printArray
     * PURPOSE: Print array elements.
     */
    private static void printArray(String[] arr) {
        for (String word : arr) {
            System.out.println(word);
        }
    }

    /*
     * Collections vs Collection explanation (paraphrased + cited)
    /*
     * Collections vs. Collection (and class vs. interface)
     *
     * 1) Collection (interface):
     *    - java.util.Collection is an INTERFACE that defines a common set of behaviors (a contract)
     *      for data structures that represent a group of elements (like add, remove, size, iterator).
     *    - Many concrete structures implement it indirectly, such as List and Set implementations.
     *
     * 2) Collections (class):
     *    - java.util.Collections is a UTILITY CLASS (a class full of static methods) that performs
     *      operations/algorithms ON collections, such as sort(), shuffle(), reverse(), and more.
     *    - It does not store data itself; it provides reusable algorithms and helpers.
     *
     * 3) Class vs. Interface (broader difference):
     *    - A class can provide implementation (actual code), have fields/state, constructors, and can be instantiated.
     *    - An interface mainly defines method signatures (the “what”); implementing classes provide the “how”.
     *      Interfaces enable polymorphism: code can depend on the interface type (e.g., Collection or List)
     *      instead of a specific implementation (e.g., ArrayList).
     *
     * Sources (official docs):
     * - java.util.Collections (Java SE 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html
     * - java.util.Collection (Java SE 8):  https://docs.oracle.com/javase/8/docs/api/java/util/Collection.html
     * - Java Tutorials: The Collection Interface:
     *   https://docs.oracle.com/javase/tutorial/collections/interfaces/collection.html
     */
}