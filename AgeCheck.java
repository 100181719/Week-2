import java.util.Scanner;
import java.time.Year;

public class AgeCheck {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        int birthYear = Year.now().getValue() - age;

        System.out.println("You were born in: " + birthYear);

        if (age >= 18) {
            System.out.println("You are 18 or older.");
        } else {
            System.out.println("You are under 18.");
        }

        input.close();
    }
}