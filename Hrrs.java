package exam;
import java.util.Scanner;
import java.util.ArrayList;
 class Reservation 
{ String reservationId;
  String customerName;
  String roomNumber;
  int daysBooked;
  
  Reservation(String reservationId,String customerName,String roomNumber,int daysBooked)
  {
	  this.reservationId = reservationId;
	  this.customerName = customerName;
	  this.roomNumber = roomNumber;
	  this.daysBooked = daysBooked;
  }
	
  public String toString()
  {
	  return "ReservationId : "+ reservationId + "  Customer Name : " +customerName+ "  Room Number = "+roomNumber+"  Days Booked - "+ daysBooked ;
  }
}

public class Hrrs 
{ public static void main (String args[])
	{
	  ArrayList<Reservation> hotel = new ArrayList<>();
	  Scanner sc = new Scanner(System.in);
	  
	  while( true )
	  {
		  System.out.println("$$$------- Hotel -------$$$");
		  System.out.println("1.New Reservation");
		  System.out.println("2.Cancel Reservation");
		  System.out.println("3.Update Reservation Duration ");
		  System.out.println("4.All Reservation");
		  System.out.println("5.Exit");
		  int choice = sc.nextInt();
		  sc.nextLine();
		  
		  switch(choice)
			{
			case 1 :
				System.out.println("Enter Reservation ID");
				String reservationId = sc.nextLine();
				System.out.println("Enter Customer Name");
				String customerName = sc.nextLine();
				System.out.println("Enter Room Number");
				String roomNumber = sc.nextLine();
				System.out.println("Duration - days booked for");
				int daysBooked =sc.nextInt();
				sc.nextLine();
				
				hotel.add(new Reservation (reservationId, customerName, roomNumber, daysBooked));
				System.out.println("New Reservation Added");
				break;
				
			case 2 :
				System.out.println("Enter Reservation ID");
				String res = sc.nextLine();
				boolean tiger = false;
				for (Reservation x : hotel)
				{
					if (x.reservationId.equals(res));
					{
						hotel.remove(x);
						tiger = true;
						System.out.println(" Reservation Cancelled");
						break;
					}
				}
				if(!tiger)
				{
					System.out.println("Incorrect Reservation ID");
				}
				break;
				
			case 3 :
				System.out.println("Enter Reservation ID");
				String res2 = sc.nextLine();
				boolean mark = false;
				for (Reservation y : hotel)
				{
					if (y.reservationId.equals(res2));
					{
						System.out.println("Enter Updated Number of days");
						int days = sc.nextInt();
						sc.nextLine();
						mark = true;
						y.daysBooked = days;
						System.out.println(" Reservation Updated");
						break;
						
					}
				}
				if(!mark)
				{
					System.out.println("Incorrect Reservation ID");
				}
				break;
				
				
			case 4 :
				System.out.println("Displaying all Reservation ");
				if(hotel.isEmpty())
					{ System.out.println(" No Reservation");}
				else
					{ 
					for (Reservation a : hotel)									
				     {
					System.out.println(a);
				     }
					}
				break;
				
			case 5 :
				System.out.println("Exiting ....");
				sc.close();
				return;
				
		    default : System.out.println("Invalaid Choice !");
		
		 }	
		}
	  }
	}
