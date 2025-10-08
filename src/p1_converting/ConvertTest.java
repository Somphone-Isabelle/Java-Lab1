package p1_converting;


public class ConvertTest {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter '1' for weight converting, or '2' for temperature converting : ");
        int ConvertType = scanner.nextInt();
        if (ConvertType == 1) {
            System.out.print("Enter the weight value :");
            double weight = scanner.nextDouble();
            System.out.print("Enter '1' for convert LB -> KG or '2' for convert KG -> LB :");
            int choice = scanner.nextInt();

            if (choice == 1) {
                double result = Convert.getMass(weight,choice);
                System.out.printf("%.2f LB is %.2f KG%n", weight, result);
            }
            else if (choice == 2) {
                double result = Convert.getMass(weight,choice);
                System.out.printf("%.2f KG is %.2f LB%n", weight, result);
            }
            else {
                System.err.println("Error");
            }
        }
        else if (ConvertType == 2) {
            System.out.print("Enter the temperature value :");
            double temp = scanner.nextDouble();
            System.out.print("Enter '1' for convert C -> F or '2' for convert F -> C :");
            int choice = scanner.nextInt();

            if (choice == 1) {
                double result = Convert.getTemperature(temp,choice);
                System.out.printf("%.2f C is %.2f F%n", temp, result);
            }
            else if (choice == 2) {
                double result = Convert.getTemperature(temp,choice);
                System.out.printf("%.2f F is %.2f C%n", temp, result);
            }
            else {
                System.err.println("Error");
            }

        }
        else {
            System.err.println("Invalid input");
        }
    }

}
