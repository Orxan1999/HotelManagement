package Model;

public class Guest {

    private int id;
    private String name;
    private Room[] reservedRooms;
    int count;

    public Guest(int id, String name){
        this.id=id;
        this.name=name;
        this.reservedRooms= new Room[2];
    }

    public void reserveRoom(Room room){
        if(room.isAvailable()){
            if(count==2){
                System.out.println("You have reached the maximum capacity");
                return;
            }
            else{
                reservedRooms[count++]=room;
                room.changeAvailability(false);
                System.out.println("Room " +room.getRoomNumber()+" reserved for guest "+this.name);
                return;
            }

        }
        else{
            System.out.println("This room is not available");
        }
    }

    public void printReservedRooms(){
        if(count==0){
            System.out.println("No room reserved for guest "+name);
            return;
        }
        System.out.println("Reserved rooms of guest "+name+" :");
        for(int i=0;i<reservedRooms.length;i++){
            if(reservedRooms[i]!=null){
                reservedRooms[i].printInfo();
            }

        }
    }

    public String getName(){
        return this.name;
    }




}
