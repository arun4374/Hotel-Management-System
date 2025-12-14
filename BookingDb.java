import java.util.*;
import java.io.*;
import java.time.*;
public class BookingDb {
   private String bookingId;
   private String roomId;
   private String guestName;
   private LocalDate checkIn;
   private LocalDate checkOut;
   private double totalAmount;
   private String status;

    public BookingDb(String bookingId, LocalDate checkOut, LocalDate checkIn, String guestName, String roomId, String status, double totalAmount) {
      
        this.bookingId = bookingId;
        this.checkOut = checkOut;
        this.checkIn = checkIn;
        this.guestName = guestName;
        this.roomId = roomId;
        this.status = status;
        this.totalAmount = totalAmount;
    }




    public String getBookingId() {
        return bookingId;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getGuestName() {
        return guestName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }



    @Override
    public String toString(){
        return "Booking iD: "+bookingId+" | "+"CheckOut: "+checkOut+" | "+"ChechIn: "+checkIn+"GuestName: "+guestName+" | "+"Room ID: "+roomId+" | "+"Status: "+status+" | "+"TotalAmont: "+totalAmount+" | ";
    }

}
