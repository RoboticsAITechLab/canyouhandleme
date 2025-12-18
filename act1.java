import java.util.Scanner;;

public class act1 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter two numbers to add: ");
            int num1 = scanner.nextInt();
            int num2 = scanner.nextInt();
            int z = num1 / num2;
            System.out.println("The divided is: " + z);
        }
        catch (ArithmeticException ex) {
            System.out.println("Error: Division by zero is not allowed.");
            System.out.println(ex.toString());
        }
        finally {
            System.out.println("Execution completed.");
        }
        
            
        
    }
}