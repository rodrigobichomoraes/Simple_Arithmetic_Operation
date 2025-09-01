// This code makes a simple math operation
import java.util.Scanner;
public class operationsTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int SubtractionFirstNumber;
        int SubtractionSecondNumber;
        int SumFirstNumber;
        int SumSecondNumber;
        int MultiplicationFirstNumber;
        int MultiplicationSecondNumber;
        int DivisionFirstNumber;
        int DivisionSecondNumber;

        System.out.print("Enter the first number to be subtracted: ");
        SubtractionFirstNumber = input.nextInt();
        System.out.print("Enter the second number to be subtracted: ");
        SubtractionSecondNumber = input.nextInt();
        System.out.println("The result is: " + (SubtractionFirstNumber - SubtractionSecondNumber));

        System.out.print("Enter the first number to be summed: ");
        SumFirstNumber = input.nextInt();
        System.out.print("Enter the second number to be summed: ");
        SumSecondNumber = input.nextInt();
        System.out.println("The result is: " + (SumFirstNumber + SumSecondNumber));

        System.out.print("Enter the first number to be multiplied: ");
        MultiplicationFirstNumber = input.nextInt();
        System.out.print("Enter the second number to be multiplied: ");
        MultiplicationSecondNumber = input.nextInt();
        System.out.println("The result is: " + (MultiplicationFirstNumber * MultiplicationSecondNumber));

        System.out.print("Enter the first number to be divisible by: ");
        DivisionFirstNumber = input.nextInt();
        System.out.print("Enter the second number to be divisible by: ");
        DivisionSecondNumber = input.nextInt();
        System.out.println("The result is: " + (DivisionFirstNumber / DivisionSecondNumber));

        System.out.println("Your results summed are: " + ((SubtractionFirstNumber - SubtractionSecondNumber)+(SumFirstNumber + SumSecondNumber)+(MultiplicationFirstNumber * MultiplicationSecondNumber)+(DivisionFirstNumber / DivisionSecondNumber)));
    }
}
