import java.util.Scanner;

public class TimesTableRestart {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char choice;

        do {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            for (int i = 1; i <= 12; i++) {
                System.out.println(i + " x " + number + " = " + (i * number));
            }

            System.out.print("Do you want to try another number? (y/n): ");
            choice = input.next().toLowerCase().charAt(0);

        } while (choice == 'y');

        System.out.println("Goodbye!");

        input.close();
    }
}
