import java.io.*;
import java.util.*;

public class Task3 {
    private static final List<String> AVAILABLE_COURSES = Arrays.asList(
            "Java", "Python", "Data Science", "Web Development", "Machine Learning",
            "Databases", "Algorithms", "Cloud Computing", "DevOps", "Cybersecurity"
    );
    private static final String REGISTRATION_FILE = "registration.txt"; // общий файл

    @Deprecated
    public static void validateOld(StudentForm student) {
        System.out.println("Old validation (deprecated)");
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Validator validator = new Validator();
        StudentForm student = null;

        boolean valid = false;
        while (!valid) {
            System.out.println("\n=== Заполнение анкеты студента ===");
            System.out.print("Фамилия: ");
            String surname = scanner.nextLine();
            System.out.print("Имя: ");
            String name = scanner.nextLine();
            System.out.print("Отчество: ");
            String patronymic = scanner.nextLine();
            System.out.print("Группа (ЭУ-201, ЭУ-202, ЭУ-203): ");
            String group = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.println("\nДоступные курсы (выберите номера через пробел):");
            for (int i = 0; i < AVAILABLE_COURSES.size(); i++) {
                System.out.println((i+1) + ". " + AVAILABLE_COURSES.get(i));
            }
            System.out.print("Ваш выбор: ");
            String[] choices = scanner.nextLine().split("\\s+");
            List<String> selected = new ArrayList<>();
            for (String ch : choices) {
                try {
                    int idx = Integer.parseInt(ch) - 1;
                    if (idx >= 0 && idx < AVAILABLE_COURSES.size()) {
                        selected.add(AVAILABLE_COURSES.get(idx));
                    }
                } catch (NumberFormatException ignored) {}
            }

            student = new StudentForm(surname, name, patronymic, group, email, selected);

            if (validator.validate(student)) {
                valid = true;
                System.out.println("\n✅ Данные успешно проверены!");
            } else {
                System.out.println("\n❌ Ошибки валидации:");
                for (String err : validator.getErrors()) {
                    System.out.println("  - " + err);
                }
                System.out.println("Пожалуйста, исправьте данные.\n");
            }
        }

        // Сохранение в общий файл с дозаписью (append)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REGISTRATION_FILE, true))) {
            File f = new File(REGISTRATION_FILE);
            // Добавляем разделитель, если файл уже существует и не пуст
            if (f.exists() && f.length() > 0) {
                writer.write("\n----------------------------------------\n");
            }
            writer.write(student.toString());
            writer.write("\n");
            System.out.println("\n✅ Данные студента добавлены в файл: " + REGISTRATION_FILE);
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }

        scanner.close();
    }
}