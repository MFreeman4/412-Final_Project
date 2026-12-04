public abstract class user {
    private int id;
    private String username;
    private String passHash;

    public abstract String getRole();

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
