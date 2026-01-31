import Model.Guest;
import Model.Room;
import Service.HotelService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Room room1=new Room(1,"Single",100);
        Room room2=new Room(2,"Double",200);
        Room room3=new Room(3,"Suite",300);
        Room room4=new Room(4,"Double",400);
        Room room5=new Room(5,"Single",500);

        HotelService hotelService=new HotelService();
        hotelService.addRoom(room1);
        hotelService.addRoom(room2);
        hotelService.addRoom(room3);
        hotelService.listAvailableRooms();


        Guest guest1=new Guest(1,"Orxan");
        guest1.reserveRoom(room2);

        room3.reserve(guest1);
        guest1.reserveRoom(room4);




    }
}