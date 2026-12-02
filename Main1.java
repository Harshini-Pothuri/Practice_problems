//1. Program to check whether a triangle is equilatoral, Isosceles or Scalence.
import java.util.*;
public class Main1 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
      if(a==b && b==c) System.out.println("Equilateral");
      else if(a==b || b==c || a==c) System.out.println("Isosceles");
      else System.out.println("Scalene");
    }
}
//2. Write a program to display the given digit(0 to 9) in words as follows
public class Main1 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      switch(n)
      {
        case 1: System.out.println("One");
                break;
        case 2: System.out.println("Two");
                break;
        case 3: System.out.println("Three");
                break;
        case 4: System.out.println("Four");
                break;
        case 5: System.out.println("Five");
                break;
        case 6: System.out.println("Six");
                break;
        case 7: System.out.println("Seven");
                break;
        case 8: System.out.println("Eight");
                break;
        case 9: System.out.println("Nine");
                break;
        default:
        System.out.println("Invalid number");
      }
    }
}