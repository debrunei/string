import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.print("Enter a second number: ");
        int secondnumber = input.nextInt();

        System.out.println("Sum = "  + (number + secondnumber));
        System.out.println("Difference = "  + (number - secondnumber));
        System.out.println("Product = "  + (number * secondnumber));
        System.out.println("Quotient = "  + (number / secondnumber));
        System.out.println("Remainder: = "  + (number % secondnumber));
        System.out.println("The greatest number = " + Math.max(number, secondnumber) );

        System.out.print("Enter your name: ");
        String name = input.next();
        name += " really";
        System.out.print("Enter your favorite food: ");
        String food = input.next();
        System.out.println(name + " Loves " + food + "!");


        System.out.print("Enter the base: ");
        int base = input.nextInt();
        System.out.print("Enter the exponent: ");
        int exponent = input.nextInt();
        System.out.println("Base^exponent is " + Math.pow(base, exponent));





    }

}
