package ru.itis.inf602.lab1_15;

public class Main {
    public static void main(String ... args) {
        Person person = new Person("Иванов ИИ", Gender.Female);

        if (person.getGender() == Gender.Female) {
            System.out.println("Женский");
        } else {
            System.out.println("Мужской");
        }

        switch (person.getGender()) {
            case Gender.Male : System.out.println("Мужской"); break;
            case Gender.Female: System.out.println("Женский"); break;
        }

        System.out.println(Gender.Female);
        System.out.println(Gender.Female.shortName());
    }
}
