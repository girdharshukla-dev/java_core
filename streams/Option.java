package streams;

import java.util.Optional;

public class Option {
    public static void main(String[] args) {
        String name = (String) Optional.ofNullable(null).orElse("Default");
        // String name = null;
        System.out.println(name);
    }
}
