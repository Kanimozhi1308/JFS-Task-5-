package advancedjava.task_five;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // Taking Birth date as input
        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        String inputDate = scanner.nextLine();

        // Convert string to LocalDate
        LocalDate birthDate = LocalDate.parse(inputDate);

        // Get current date
        LocalDate currentDate = LocalDate.now();

        // Calculate period between birth date and current date
        Period age = Period.between(birthDate, currentDate);

        // Display the result
        System.out.printf("Your age is: %d years, %d months, and %d days.%n",age.getYears(), age.getMonths(), age.getDays());

        scanner.close();
    }
}