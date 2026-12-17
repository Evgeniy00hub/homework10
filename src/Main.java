import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1.");
        String fullName = "Ivanov Ivan Ivanovich";
        String firstName = "Иван";
        String middleName = "Иванович";
        String lastName = "Иванов";
        String fullName1 = lastName + firstName + middleName;
        System.out.println("Ф. И. О. сотрудника - " + lastName + " " + firstName + " " + middleName);

        System.out.println("Задача 2.");
        String fullName2 = "Ivanov Ivan Ivanovich";
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета " + fullName2.toUpperCase());

        System.out.println("Задача 3.");
        String fullName3 = "Иванов Семён Семёнович";
        String fullName3True = fullName3.replace("ё", "е");
        System.out.println("Данные Ф. И. О. сотрудника - " + fullName3True);
    }
}