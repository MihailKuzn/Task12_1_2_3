import java.lang.annotation.*;

// Аннотация для проверки непустых строк
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotEmpty {
    String message() default "Поле не должно быть пустым";
}

// Аннотация для проверки группы
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface GroupValid {
    String[] allowedGroups() default {"ЭУ-201", "ЭУ-202", "ЭУ-203"};
    String message() default "Группа не входит в список допустимых";
}

// Аннотация для проверки email
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface EmailValid {
    String message() default "Некорректный email (должен содержать @ и заканчиваться на .com или .ru)";
}

// Аннотация для проверки длины строки (дополнительно)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Size {
    int min() default 3;
    int max() default 100;
    String message() default "Длина строки должна быть в заданных пределах";
}

// Аннотация для проверки выбора курсов
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface CoursesSelected {
    String message() default "Необходимо выбрать хотя бы один курс";
}