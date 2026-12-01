//Program to find the given character is vowel or consonant and check whether triangle is valid or not.?
import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      char ch=sc.next().charAt(0);
      if("aeiouAEIOU".contains(String.valueOf(ch))) System.out.println(ch+" is vowel");
      else System.out.println(ch+" is not vowel");
      int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
      if(a+b>c && b+c>a &&c+a>b) System.out.println("Valid triangle");
      else System.out.println("Not Valid triangle");
    }
}
