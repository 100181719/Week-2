import java.util.Scanner;

public class GradeConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter letter grade (A-F): ");
        char grade = input.next().toUpperCase().charAt(0);

        if (grade == 'A') {
            System.out.println("1st");
        } else if (grade == 'B') {
            System.out.println("2:1");
        } else if (grade == 'C') {
            System.out.println("2:2");
        } else if (grade == 'D') {
            System.out.println("3rd");
        } else if (grade == 'E') {
            System.out.println("Ordinary");
        } else if (grade == 'F') {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid grade.");
        }

        input.close();
    }
}