package min_length;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        User user = new User("abc"); // too short
        Validator.validate(user);

        User user2 = new User("girdhar");
        Validator.validate(user2);
    }
}
