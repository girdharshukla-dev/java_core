package not_null;

public class Main {
    public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
        User user = new User(null);
        Validator.validate(user);
    }
}
