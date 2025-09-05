public class User {

    @MaxLength(value = 10)
    String username;

    int age;
    User(String username , int age){
        this.username = username ;
        this.age = age ;
    }
}
