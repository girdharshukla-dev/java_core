public class Worker {
    @LogExecution
    public void doImportantTask(){
        System.out.println("Doing something important");
    }

    @LogExecution
    public void greetuser(String name){
        System.out.println("Hello : " + name);
    }

    @LogExecution
    public void showUser(String name , int age){
        System.out.println("Name : " + name + " Age : " + age);
    }

    public void doRegularTask(){
        System.out.println("Doing regular task");
    }
}
