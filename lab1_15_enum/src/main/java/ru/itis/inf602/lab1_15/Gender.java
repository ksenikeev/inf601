package ru.itis.inf602.lab1_15;

public enum Gender {
    Male("Мужской"),
    Female("Женский");

    private String name;

    Gender(String name) {
        this.name = name;
    }

    public Character shortName() {
        return switch (this) {
            case Gender.Male -> 'М';
            case Gender.Female -> 'Ж';
        };
    }

    public String toString() {
        return switch (this) {
            case Gender.Male -> "Мужской";
            case Gender.Female -> "Женский";
        };
    }
}

/*
public class Gender {
    public static Gender Male = new Gender();
    public static Gender Female = new Gender();
}
*/
