package basics;
import java.util.Scanner;

public class Calcu {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean davam = true;
        while (davam){
        System.out.print("Enter first number: ");
        double x = scanner.nextDouble();
        
        System.out.print("Enter second number: ");
        double y = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter operation (toplama, cixma, vurma, bolme): ");
        String operator = scanner.nextLine();

        switch (operator) {
            case "toplama":
                System.out.println("Result: " + (x + y));
                break;
            case "cixma":
                System.out.println("Result: " + (x - y));
                break;
            case "vurma":
                System.out.println("Result: " + (x * y));
                break;
            case "bolme":
                if (y == 0) {
                    System.out.println("0-a bolmek olmaz!");
                } else {
                    System.out.println("Result: " + (x / y));
                }
                break;
            default:
                System.out.println("Yanlis operator!");
        }
    }
        scanner.close();
    }
}