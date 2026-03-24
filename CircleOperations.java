import java.util.*;

public class CircleOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.println("Circumference: " + calculateCircumference(r));
        System.out.println("Area: " + calculateArea(r));

        sc.close();
    }

    static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }

    static double calculateArea(double r) {
        return Math.PI * r * r;
    }
}