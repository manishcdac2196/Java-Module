package exam;
import java.util.*;
public class HotelResSys 
{
	public static void main(String args[])
  {
	try {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter Room Number ");
		int num = sc.nextInt();
		
		System.out.println(" Enter Duration of Stay ");
		int days = sc.nextInt();
		
		
		int [] Reservation = {1,2,3,4,5,6,7,8,9,10};
		
		System.out.println(" Enter Reservation Number ");
		int res = sc.nextInt();
		System.out.println(" Reservation Id =  "+Reservation[res]);
		
		
	     }
	catch(InputMismatchException a)
	{
		System.out.println("Error !~~~~~ Room Number Should be Numerical");
	}
	catch(IllegalArgumentException b)
	{
		System.out.println("Error !~~~~~ Duration of Stay cannot be negative");
	}
	catch(ArrayIndexOutOfBoundsException c)
	{
		System.out.println("Error !~~~~~ Enter Reservation number from 0 to 9 ");
	}
	finally 
	{
		System.out.println(" ");
		System.out.println(" Hotel Room Reservation System completed ");
	}
	
	
  }

}
