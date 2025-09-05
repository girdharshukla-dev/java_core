package min_length;

public class User {
    @MinLength(5)
    String username;

    public User(String username){
        this.username = username;
    }
}