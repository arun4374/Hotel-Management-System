import java.io.*;
import java.util.*;
import java.time.*;

public class DataExtraction {

    public List<Rooms> loadRooms() throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("rooms_db.txt"));
        List<Rooms> roomList = new ArrayList<>();
        String line;

        br.readLine();
       while ((line=br.readLine()) != null) { 

        String[] parts = line.split(",");
        String roomId = parts[0]; //  "R101"
        String type = parts[1]; // "Single"
        int floor =Integer.parseInt(parts[2]); // "1"
        int capacity = Integer.parseInt(parts[3]); // "3"
        int price = Integer.parseInt(parts[4]); // "1500"
        String status = parts[5]; // "Available"

        

        Rooms room = new Rooms(capacity, floor, price, roomId, status, type);
        roomList.add(room);

       }

       return roomList;
    }
    public List<BookingDb> loadBooking() throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("booking_db.txt"));
        List<BookingDb> bookingList = new ArrayList<>();
        String line;
        br.readLine();
        while((line=br.readLine())!=null){
            String[] parts = line.split(",");
            String bookingId = parts[0];
            String roomId = parts[1];
            String guestName = parts[2];
            LocalDate checkIn = LocalDate.parse(parts[3]);
            LocalDate checkOut = LocalDate.parse(parts[4]);
            double totalAmount = Double.parseDouble( parts[5]);
            String status =parts[6];
            BookingDb bookings=new BookingDb(bookingId,checkOut,checkIn,guestName,roomId,status,totalAmount);
            bookingList.add(bookings);

        }
        return bookingList;

    }
    
}
