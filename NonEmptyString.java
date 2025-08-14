package advancedjava.task_five;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NonEmptyString {
    public static void main(String[] args) {

        // Given List
        List<String> strings = Arrays.asList("abc", "", "bc", "efg", "abcd", "", "jkl");

        // Filtering non-empty strings
        List<String> nonEmptyString = strings.stream().filter(s -> !s.isEmpty()).collect(Collectors.toList());

        // Printing the non-empty list
        System.out.println("Non-empty string : " + nonEmptyString);
    }
}