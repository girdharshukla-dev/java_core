import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IllegalAccessException, InvocationTargetException {
        Worker worker = new Worker();
        Method[] methods = Worker.class.getDeclaredMethods();
        for(Method method : methods){
            if(!method.isAnnotationPresent(LogExecution.class)){
                if(method.getParameterCount() == 0){
                    method.invoke(worker);
                }
                continue;
            }

            System.out.println("[LOG] Running : " + method.getName());

            Class<?>[] paramTypes = method.getParameterTypes();
            List<Object> arguments = new ArrayList<>();

            for(Class type : paramTypes){
                if(type == String.class){
                    arguments.add("Girdhar");
                }else if(type == int.class){
                    arguments.add(19);
                }else{
                    arguments.add(null);
                }
            }
            method.invoke(worker , arguments.toArray(new Object[0]));
        }
    }
}