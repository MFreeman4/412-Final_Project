import java.util.ArrayList;

public abstract class User {
    private int id;
    private String username;
    private String passHash;
    static private ArrayList<User> allUsers = new ArrayList<User>();


    public abstract String getRole();

    static public ArrayList<User> getAllUsers(){
        return allUsers;
    }


    public static String showAllUsers(ArrayList<User> user ){
        String customers="";
        for(User c:user){
            customers = customers + c.getUsername() + "\n";
        }
        return customers;
    }



    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassHash() {
        return passHash;
    }



}
