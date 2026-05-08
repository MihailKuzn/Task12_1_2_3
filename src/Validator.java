import java.lang.reflect.Field;
import java.util.*;

class Validator {
    private List<String> errors = new ArrayList<>();

    public boolean validate(Object obj) {
        errors.clear();
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object value = field.get(obj);

                // 1. Проверка @NotEmpty
                if (field.isAnnotationPresent(NotEmpty.class)) {
                    NotEmpty annotation = field.getAnnotation(NotEmpty.class);
                    if (value == null || (value instanceof String && ((String) value).trim().isEmpty())) {
                        errors.add(annotation.message() + " (поле: " + field.getName() + ")");
                    }
                }

                // 2. Проверка @Size
                if (field.isAnnotationPresent(Size.class)) {
                    Size size = field.getAnnotation(Size.class);
                    if (value instanceof String) {
                        String str = (String) value;
                        if (str.length() < size.min() || str.length() > size.max()) {
                            errors.add(size.message() + " (поле: " + field.getName() + ")");
                        }
                    }
                }

                // 3. Проверка @GroupValid
                if (field.isAnnotationPresent(GroupValid.class)) {
                    GroupValid groupValid = field.getAnnotation(GroupValid.class);
                    if (value instanceof String) {
                        String group = (String) value;
                        boolean allowed = false;
                        for (String g : groupValid.allowedGroups()) {
                            if (g.equals(group)) {
                                allowed = true;
                                break;
                            }
                        }
                        if (!allowed) {
                            errors.add(groupValid.message() + " (поле: " + field.getName() + ")");
                        }
                    }
                }

                // 4. Проверка @EmailValid
                if (field.isAnnotationPresent(EmailValid.class)) {
                    EmailValid emailValid = field.getAnnotation(EmailValid.class);
                    if (value instanceof String) {
                        String email = (String) value;
                        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)\\.(com|ru)$")) {
                            errors.add(emailValid.message() + " (поле: " + field.getName() + ")");
                        }
                    }
                }

                // 5. Проверка @CoursesSelected
                if (field.isAnnotationPresent(CoursesSelected.class)) {
                    CoursesSelected cs = field.getAnnotation(CoursesSelected.class);
                    if (value instanceof List) {
                        List<?> list = (List<?>) value;
                        if (list == null || list.isEmpty()) {
                            errors.add(cs.message() + " (поле: " + field.getName() + ")");
                        }
                    }
                }

            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return errors.isEmpty();
    }

    public List<String> getErrors() {
        return errors;
    }
}