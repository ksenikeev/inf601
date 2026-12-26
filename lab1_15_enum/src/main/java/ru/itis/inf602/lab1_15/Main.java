package ru.itis.inf602.lab1_15;

public class Main {
    public static void main(String ... args) {
        Person person1 = new Person("Иванов",
                "Иван", "Иванович", Gender.Male);

        Person person2 = new Person();

        person2.setLastName("Петрова");
        person2.setGender(Gender.Female);

        System.out.println(Gender.Female.value());
        System.out.println(Gender.Male.value());

    }
}
