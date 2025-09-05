public class Main {
    public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
        User user = new User("Girdhar" , 19);
        Validator.validate(user);
    }
}
