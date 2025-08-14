package advancedjava.task_five;

import java.util.stream.Stream;

public class Uppercase {
    public static void main(String[] args) {
        
        // Given Stream of Strings
        Stream<String> names = Stream.of("aBc", "d", "ef");

        // Using map() to convert each string to UpperCase
        names.map(String::toUpperCase).forEach(System.out::println); // printing each element
    }
}
