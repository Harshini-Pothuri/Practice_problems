//1.Program to input basic salary of an employee and calculate its gross salary according to following.
//Basic Salary <=10000 	==> HRA=20%, DA=80%
//Basic Salary <=20000    ==> HRA=25%, DA=90%
//Basic Salary >20000     ==> HRA=30%, DA=95% 

public class D4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        double hra, da, gross;
        if (basic <= 10000) {
            hra = basic * 20 / 100;
            da = basic * 80 / 100;
        } 
        else if (basic <= 20000) {
            hra = basic * 25 / 100;
            da = basic * 90 / 100;
        } 
        else {
            hra = basic * 30 / 100;
            da = basic * 95 / 100;
        }
        gross = basic + hra + da;
        System.out.println("HRA = " + hra);
        System.out.println("DA = " + da);
        System.out.println("Gross Salary = " + gross);
    }
}