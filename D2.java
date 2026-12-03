//9. Write a program to read temperature in centigrade and display a suitable message according to temperature state below:
		// Temp < 0 then Freezing weather
		// Temp 0-10 then Very Cold weather
		// Temp 10-20 then Cold weather
		// Temp 20-30 then Normal in Temp
		// Temp 30-40 then Its Hot
		// Temp >=40 then Its Very Hot

public class D2 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int t=sc.nextInt();
      if(t<0) System.out.println("freezing weather");
      else if(t>0 && t<10) System.out.println("Very cold");
      else if(t>10 && t<20) System.out.println("Cold weather");
      else if(t>20 && t<30) System.out.println("Normal in Temp");
      else if(t>30 && t<40) System.out.println("Its Hot");
      else System.out.println("Its very Hot");
    }
}

//10. Write a program to display season by taking the input as month.
		// Assume: 3, 4, 5 	– Summer
		// 6, 7, 8, 9 		– Rainy
		// 10, 11, 12, 1, 2 	-- Winter


public class D2 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      switch(n)
      {
        case 1,2,10,11,12: System.out.println("winter");
                break;
        case 3,4,5: System.out.println("summer");
                break;
        case 6,7,8,9: System.out.println("rainy");
                break;
        default:
        System.out.println("Invalid season");
      }
    }
}
