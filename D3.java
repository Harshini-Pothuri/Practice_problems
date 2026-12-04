//11. Program to find the roots of the quadratic equation
public class D3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a,b,c values: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = b * b - 4 * a * c;
        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Root 1 = " + r1);
            System.out.println("Root 2 = " + r2);
        }
        else if (d == 0) {
            double r = -b / (2 * a);
            System.out.println("Roota are equal and Both roots are = " + r);
        }
        else {
            System.out.println("Roots are imaginary");
        }
    }
}