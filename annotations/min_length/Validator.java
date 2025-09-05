package min_length;

import java.lang.reflect.Field;

public class Validator {
    public static void validate(Object obj) throws IllegalAccessException{
        Class<?> clazz = obj.getClass();
        for(Field field : clazz.getDeclaredFields()){
            if(field.isAnnotationPresent(MinLength.class)){
                MinLength minLength = field.getAnnotation(MinLength.class);
                field.setAccessible(true);
                Object value = field.get(obj);
                if(value instanceof String strVal){
                    if(strVal.length() < minLength.value()){
                        System.out.println("[FAILED] Validation failed for : " + field.getName());
                    }else{
                        System.out.println("[PASSED] Looks good for : " + field.getName());
                    }
                }
            }
        }
    }
}