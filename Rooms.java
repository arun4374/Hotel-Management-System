public class Rooms {
    private String roomId;
    private String type;
    private int floor;
    private int capacity;
    private int priceperNight;
    private String status;

    public Rooms(int capacity, int floor, int priceperNight, String roomId, String status, String type) {
        this.capacity = capacity;
        this.floor = floor;
        this.priceperNight = priceperNight;
        this.roomId = roomId;
        this.status = status;
        this.type = type;
    }
  
   

    public String getRoomId() {
        return roomId;
    }

    public String getType() {
        return type;
    }

    public int getFloor() {
        return floor;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getPriceperNight() {
        return priceperNight;
    }

    public String getStatus() {
        return status;
    }
    

    @Override
    public String toString(){
        return "RoomId: "+ roomId +" | "+"Type: "+type + " | "+"Capacity: "+capacity+" | "+"Floor: "+floor+" | "+"PricePerNight: "+ priceperNight+" | "+ "Status: "+status;
    }

}
