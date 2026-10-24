//vote eligible
import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      int age=sc.nextInt();
      if(a>b) System.out.println(a+" is bigger "+b);
      else System.out.println(b+"is bigger"+a);
      if(age>18) System.out.println("Eligible for vote");
      else System.out.println("Not Eligible for vote");
    }
}