package Model;

public class Room {

    private int roomNumber;
    private String type; // (Single, Double, Suite)
    private double price;
    private boolean available;


    public Room(int roomNumber, String type, double price){
        this.available=true;
        this.roomNumber=roomNumber;
        this.price=price;
        this.type=type;
    }
    public void printInfo(){

        System.out.println("Room number: "+roomNumber+" | "+"Type: "+type+" | "+"Price: "+price);

    }

    public void reserve(Guest guest){
        if(available){

            guest.reserveRoom(this);
            available=false;
        }
        else{
            System.out.println("Room "+roomNumber+ " is not available");
        }

    }

    public boolean isAvailable(){
        return this.available;
    }

    public void changeAvailability(boolean availability){

        this.available=availability;
    }

    public int getRoomNumber(){
        return this.roomNumber;
    }


}
