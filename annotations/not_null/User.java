package not_null;

public class User {

    @NotNull
    String username;

    public User(String username){
        this.username = username;
    }
}
