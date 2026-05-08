import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Author {
    String author_name() default "Unknown";
    String book_name() default "Untitled";
    String printing_date() default "01.01.2000";
    String publishing_house() default "Unknown Publisher";
    // Дополнительные поля
    String isbn() default "000-0-00-000000-0";
    int pages() default 0;
}

