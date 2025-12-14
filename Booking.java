import java.util.*;
import java.time.*;
import java.io.*;

public class Booking {
    static Scanner scan=new Scanner(System.in);
    static DataExtraction dataExtract=new DataExtraction();

    public void booking_room()throws IOException{
        
         System.out.print("\n1.Check room Availability\n2.Show All Rooms\n3.Back");
         int userChoice=scan.nextInt();
        switch(userChoice){
            case 1:
                roomAvailable();
                break;
            case 2:
                showAllRooms();
                break;
            case 3:
                return;

        }
    }
    public void roomAvailable()throws IOException {
        System.out.print("Give check in date:");
         String  date1=scan.next();
         System.out.print("Give check out date:");
         String date2=scan.next();
         System.out.print("Give capacity:");
        int capacity=scan.nextInt();
        System.out.print("give a Room type:");
        String type=scan.next();
        LocalDate checkIn=LocalDate.parse(date1);
        LocalDate checkOut=LocalDate.parse(date2);
        LocalDate curDate=LocalDate.now();
        List<Rooms>roomCheck=dataExtract.loadRooms();
        Rooms AvailRoom =null;
        for(Rooms room:roomCheck){
            if(room.getCapacity()==capacity&&room.getType().equalsIgnoreCase(type)){
                AvailRoom=room;
                break;
            }
        }
         if(AvailRoom==null){
            System.out.print("Room not available");
             
         }
         else{
           System.out.println(AvailRoom);
            
         }
         
    }
    public void showAllRooms() throws IOException{
        List<Rooms> Allrooms = dataExtract.loadRooms();

        for(Rooms rooms:Allrooms){
            System.out.println(rooms);
        }

    }
    
}
