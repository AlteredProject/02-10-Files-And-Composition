package Task3;

import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        Room bedroom = new Room(1, 2);
        Room livingroom = new Room(2, 4);
        Room kitchen = new Room(3, 2);

        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(bedroom);
        rooms.add(livingroom);
        rooms.add(kitchen);


        Building home = new Building(rooms, 1);
        Building bigAssHotel = new Building(rooms, 69);

        System.out.println("There are " + countLampsInBuilding(home) + " lamps in the building.");
        System.out.println("There are " + countWindowsInBuilding(home) + " windows in the building.");
        System.out.println("There are " + countRoomsInBuilding(home) + " rooms in the building.");

        System.out.println(isNormal(home));
        System.out.println(isNormal(bigAssHotel));
    }

    public static int countLampsInBuilding(Building building) {
        int sum = 0;
        for(Room room : building.getRooms()) {
            sum += room.getNumberOfLamps();
        }
        return sum;
    }

    public static int countWindowsInBuilding(Building building) {
        int sum = 0;
        for(Room room : building.getRooms()) {
            sum += room.getNumberOfWindows();
        }
        return sum;
    }

    public static int countRoomsInBuilding(Building building) {
        int sum = 0;
        for (Room room : building.getRooms()) {
            sum++;
        }
        return sum;
    }

    public static boolean isNormal(Building building) {
        if (building.getNumberOfFloors() <= building.getRooms().size()) {
            return true;
        } else {
            return false;
        }
    }
}
