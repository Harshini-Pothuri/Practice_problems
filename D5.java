// Write a program to display the given number in words as follows from reverse order
public class D5 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      while(n>0){
        int r=n%10;
        n/=10;
      switch(r)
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
}