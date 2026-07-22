//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Task 1

        System.out.println();
        System.out.println("-- Task 1 --");

        String firstName = "Ivan"; // имя
        String middleName = "Ivanovich"; // отчество
        String lastName = "Ivanov"; // фамилия

        String fullName = lastName + ' ' + firstName + ' ' + middleName;

        System.out.println("Ф. И. О. сотрудника - " + fullName);

        // Task 2

        System.out.println();
        System.out.println("-- Task 2 --");

        String capsName = fullName.toUpperCase();
        System.out.println("Ф. И. О. сотрудника - " + capsName);

        // Task 3

        System.out.println();
        System.out.println("-- Task 3 --");


        fullName = "Иванов Семён Семёнович";
        fullName = fullName.replace('ё', 'е');

        System.out.println("Ф. И. О. сотрудника - " + fullName);


    }
}