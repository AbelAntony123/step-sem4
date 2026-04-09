public class ParkingLot {

    String[] table = new String[500];

    int hash(String plate){
        return Math.abs(plate.hashCode()) % table.length;
    }

    int park(String plate){

        int index = hash(plate);

        while(table[index]!=null)
            index=(index+1)%table.length;

        table[index]=plate;

        return index;
    }

    public static void main(String[] args){

        ParkingLot pl = new ParkingLot();

        System.out.println(pl.park("ABC1234"));
    }
}