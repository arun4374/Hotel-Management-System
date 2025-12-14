import java.io.IOException;
import java.util.*;
public class Main{
    static Scanner scan=new Scanner(System.in);
    static Booking bookings = new Booking();
    
    
    public static void main(String[] args) throws IOException {

        DataExtraction loadData = new DataExtraction();
        boolean isRun=true;
        while(isRun){
            System.out.println("\nENTER YOUR OPTION...\n1.Booking Room\n2.Booking Details\n3.Menu Management\n4.exit");
           int choice=scan.nextInt();
           switch(choice){
            case 1:

                bookings.booking_room();

                break;
           
            case 2:
                List<BookingDb> fullBookings = loadData.loadBooking();

                for(BookingDb b:fullBookings){
                    System.out.println(b);
                }
              //  booking_detail();
                break;
            case 3:
              //  menu_management();
                break;
            case 4:
                System.out.println("Thank You .......");
                isRun=false;
           }
           
        }
    }
}