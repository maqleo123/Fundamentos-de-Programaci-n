import java.util.Scanner;

public class suma {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ingrese n1: ");
        int num1 = scanner.nextInt();
        System.out.print("ingrese n2: ");
        int num2 = scanner.nextInt();
        int sum = num1 + num2;
        System.out.println("la suma es: " + sum);
    }
}
