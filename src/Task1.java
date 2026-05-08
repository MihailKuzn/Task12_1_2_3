/**
 * Задание 1. Стандартные аннотации: @Override, @Deprecated, @SuppressWarnings
 */

// Базовый класс Employee
class Employee {
    public void work() {
        System.out.println("Employee is working...");
    }
}

// Класс Programmer с переопределением метода
class Programmer extends Employee {
    @Override
    public void work() {
        System.out.println("Programmer is writing code...");
    }
}

// Класс с устаревшим методом
class LegacyCode {
    private static final double PI = 3.14159;

    @Deprecated
    public void oldMethod() {
        System.out.println("Old method is called. Calculation: " + (PI * 2));
    }
}

// Класс для подавления предупреждений
class Test {
    @SuppressWarnings("unused")
    public void method() {
        int unusedVariable = 42;
    }

    // Дополнительно: подавление двух других предупреждений
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void anotherMethod() {
        java.util.List rawList = new java.util.ArrayList();
        rawList.add("test");
    }
}

public class Task1 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.work();

        Programmer prog = new Programmer();
        prog.work();

        LegacyCode legacy = new LegacyCode();
        legacy.oldMethod(); // будет предупреждение компиляции

        Test test = new Test();
        test.method();
        test.anotherMethod();
    }
}