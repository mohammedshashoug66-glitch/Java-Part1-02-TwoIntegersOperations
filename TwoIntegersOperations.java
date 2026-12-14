import java.util.Scanner;
public class TwoIntegersOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int num1 = input.nextInt(), num2 = input.nextInt();
        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Quotient: " + (num2 != 0 ? ((double) num1 / num2) : "Undefined"));
        input.close();
    }
}
