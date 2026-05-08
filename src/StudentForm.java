import java.util.*;

class StudentForm {
    @NotEmpty(message = "Фамилия обязательна")
    @Size(min = 2, max = 50, message = "Фамилия должна быть от 2 до 50 символов")
    private String surname;

    @NotEmpty(message = "Имя обязательно")
    @Size(min = 2, max = 50, message = "Имя должно быть от 2 до 50 символов")
    private String name;

    @NotEmpty(message = "Отчество обязательно")
    @Size(min = 2, max = 50, message = "Отчество должно быть от 2 до 50 символов")
    private String patronymic;

    @GroupValid(allowedGroups = {"ЭУ-201", "ЭУ-202", "ЭУ-203"},
            message = "Группа должна быть: ЭУ-201, ЭУ-202 или ЭУ-203")
    private String group;

    @EmailValid
    private String email;

    @CoursesSelected
    private List<String> selectedCourses;

    // Конструктор
    public StudentForm(String surname, String name, String patronymic,
                       String group, String email, List<String> selectedCourses) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.group = group;
        this.email = email;
        this.selectedCourses = selectedCourses;
    }

    // Геттеры (для валидатора и сохранения)
    public String getSurname() { return surname; }
    public String getName() { return name; }
    public String getPatronymic() { return patronymic; }
    public String getGroup() { return group; }
    public String getEmail() { return email; }
    public List<String> getSelectedCourses() { return selectedCourses; }

    @Override
    public String toString() {
        return String.format("ФИО: %s %s %s\nГруппа: %s\nEmail: %s\nКурсы: %s",
                surname, name, patronymic, group, email, String.join(", ", selectedCourses));
    }
}