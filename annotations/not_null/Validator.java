package not_null;

import java.lang.reflect.Field;

public class Validator {
    public static void validate(Object obj) throws IllegalArgumentException, IllegalAccessException {
        Class<?> cls = obj.getClass();
        for (Field field : cls.getDeclaredFields()) {
            if (field.isAnnotationPresent(NotNull.class)) {
                field.setAccessible(true);
                Object strVal = field.get(obj);
                if (strVal instanceof String value) {
                    if (value != null) {
                        System.out.println("[SUCCESS] : " + value + " with field name as : " + field.getName());
                    }
                } else {
                    System.out.println("[FAILURE] : " + " with field name as : " + field.getName());
                }
            }
        }
    }
}