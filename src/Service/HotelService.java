package Service;

import Model.Room;

public class HotelService {

    private Room[] rooms;
    static int totalRooms=5;
    int count;


    public HotelService(){

        this.rooms=new Room[totalRooms];
    }
    public void addRoom(Room room){
        if(count==totalRooms){
            System.out.println("No free place for new room");
            return;
        }
        else{
            System.out.println("New room "+room.getRoomNumber()+" added");
            rooms[count++]=room;
            return;
        }

    }


    public void listAvailableRooms(){
        System.out.println("Available rooms:");

        for(int i=0;i<rooms.length;i++){

            if(rooms[i]!=null){
                rooms[i].printInfo();
            }
        }
    }


}
