import java.lang.reflect.Field;

public class Validator {
    public static void validate(Object obj) throws IllegalArgumentException, IllegalAccessException{
        Class<?> clazz = obj.getClass();
        for(Field field : clazz.getDeclaredFields()){
            if(field.isAnnotationPresent(MaxLength.class)){
                field.setAccessible(true);
                Object val = field.get(obj);
                MaxLength maxLength = field.getAnnotation(MaxLength.class);
                if(val instanceof String strVal){
                    if(strVal.length() < maxLength.value()){
                        System.out.println("[SUCCESS] in : " + strVal + " for field : " + field.getName());
                    }else{
                        System.out.println("[FAILED] in : " + strVal + " for field : " + field.getName());
                    }
                }
            }
        }
    }
}
