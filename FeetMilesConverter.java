import java.util.Scanner;

public class FeetMilesConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        double miles = feet / 5280;

        System.out.println("Miles: " + miles);

        System.out.print("Enter miles: ");
        double milesInput = input.nextDouble();

        double feetOutput = milesInput * 5280;

        System.out.println("Feet: " + feetOutput);

        input.close();
    }
}    

