import java.util.ArrayList;

public abstract class Equipment {
    static private ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();

    private int id;
    private String name;
    private boolean available;


    public String getName() {
        return name;
    }

    static public ArrayList<Equipment> getAllEquipment(){
        return allEquipment;
    }

    public static String showAllEquipment(ArrayList<Equipment> equipment ){
        String equipments="";
        for(Equipment c:equipment){
            equipments = equipments + c.getName() + "\n";
        }
        return equipments;
    }


}
