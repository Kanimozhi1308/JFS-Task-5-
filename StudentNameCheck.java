package advancedjava.task_five;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StudentNameCheck {
	
	public static void main(String[] args) {

        // Storing 10 student names using List
        List<String> students = Arrays.asList(
            "Anand", "Bala", "Amit", "Kiran", "Akash",
            "Priya", "Arun", "Vijay", "Aishwarya", "Meena"
        );

        // Lambda expression implementing the interface
        Student startsWithA = name -> name.startsWith("A");

        // Filtering students using the interface method in Stream
        List<String> studentName = students.stream().filter(startsWithA::check).collect(Collectors.toList());

        // Printing students who will get special gifts
        System.out.println("Students names start with 'A': " + studentName);
    }
	
	

}
